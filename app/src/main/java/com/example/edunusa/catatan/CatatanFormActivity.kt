package com.example.edunusa.catatan

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.edunusa.data.AppDatabase
import com.example.edunusa.data.entity.CatatanEntity
import com.example.edunusa.databinding.ActivityCatatanFormBinding
import kotlinx.coroutines.launch

class CatatanFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatatanFormBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCatatanFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootCatatanForm) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db = AppDatabase.getInstance(this)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnSaveNote.setOnClickListener {
            val title = binding.etTitle.text?.toString()?.trim().orEmpty()
            val subject = binding.etSubject.text?.toString()?.trim().orEmpty()
            val content = binding.etContent.text?.toString()?.trim().orEmpty()

            if (title.isBlank() || subject.isBlank() || content.isBlank()) {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            binding.btnSaveNote.isEnabled = false

            lifecycleScope.launch {
                db.catatanDao().insert(
                    CatatanEntity(
                        title = title,
                        subject = subject,
                        content = content
                    )
                )
                Toast.makeText(this@CatatanFormActivity, "Catatan berhasil disimpan!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
