package com.example.edunusa.materi

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.edunusa.R
import com.example.edunusa.data.api.RetrofitClient
import com.example.edunusa.databinding.ActivityMateriFormBinding
import kotlinx.coroutines.launch

class MateriFormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        val binding = ActivityMateriFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = false

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootMateriForm) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.appBarLayout.setPadding(0, systemBars.top, 0, 0)
            view.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        val isEdit = intent.hasExtra("id")
        val materiId = intent.getLongExtra("id", 0)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
            title = if (isEdit) "Edit Materi" else "Tambah Materi"
        }
        binding.toolbar.navigationIcon?.mutate()?.setTint(
            ContextCompat.getColor(this, R.color.white)
        )
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnSaveMateri.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etJudul.setText(intent.getStringExtra("judul"))
            binding.etDeskripsi.setText(intent.getStringExtra("pemateri"))
        }

        binding.btnSaveMateri.setOnClickListener {
            val judul = binding.etJudul.text.toString().trim()
            val pemateri = binding.etDeskripsi.text.toString().trim()

            if (judul.isBlank() || pemateri.isBlank()) {
                Toast.makeText(
                    this, "Isi judul dan nama pemateri", Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val data = mapOf("judul" to judul, "pemateri" to pemateri)
            binding.btnSaveMateri.isEnabled = false

            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.service
                    val response = if (isEdit) {
                        api.editMateri(RetrofitClient.API_KEY, "eq.$materiId", data)
                    } else {
                        api.addMateri(RetrofitClient.API_KEY, data)
                    }
                    if (response.isSuccessful) {
                        finish()
                    } else {
                        Toast.makeText(
                            this@MateriFormActivity,
                            "Gagal: ${response.code()}", Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this@MateriFormActivity,
                        "Koneksi gagal", Toast.LENGTH_SHORT
                    ).show()
                }
                binding.btnSaveMateri.isEnabled = true
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
