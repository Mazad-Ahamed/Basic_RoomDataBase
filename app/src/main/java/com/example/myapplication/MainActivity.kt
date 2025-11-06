package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.Database.Note
import com.example.myapplication.Database.NoteDataBase
import com.example.myapplication.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private lateinit var db : NoteDataBase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        db = NoteDataBase.getDatabase(this)

        binding.button.setOnClickListener {
            val noteText = binding.editText.text.toString().trim()

            if (noteText.isNotEmpty()) {
                lifecycleScope.launch {
                    // Insert new note
                    db.notedao().insertdata(Note(name = noteText))

                    // Fetch all notes
                    val notes = db.notedao().getAllData()

                    // Update UI on main thread
                    withContext(Dispatchers.Main) {
                        binding.text.text = notes.joinToString("\n") { it.name }
                        binding.editText.text.clear()
                    }
                }
            } else {
                Toast.makeText(this, "Please enter a note", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
