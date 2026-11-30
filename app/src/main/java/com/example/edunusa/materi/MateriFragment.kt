package com.example.edunusa.materi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.edunusa.data.api.RetrofitClient
import com.example.edunusa.data.model.Materi
import com.example.edunusa.databinding.FragmentMateriBinding
import kotlinx.coroutines.launch

class MateriFragment : Fragment() {
    private var _binding: FragmentMateriBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: MateriAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMateriBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.toolbar.title = "Materi Belajar"

        adapter = MateriAdapter(
            onEdit = { materi -> openForm(materi) },
            onDelete = { materi -> confirmDelete(materi) }
        )
        binding.rvMateri.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMateri.adapter = adapter
        binding.fabAddMateri.setOnClickListener { openForm() }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) loadMateri()
    }

    private fun openForm(materi: Materi? = null) {
        val intent = Intent(requireContext(), MateriFormActivity::class.java)
        if (materi != null) {
            intent.putExtra("id", materi.id)
            intent.putExtra("judul", materi.judul)
            intent.putExtra("pemateri", materi.pemateri)
        }
        startActivity(intent)
    }

    private fun loadMateri() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val materi = RetrofitClient.service.getMateri(
                    RetrofitClient.API_KEY
                )
                if (_binding == null) return@launch
                adapter.updateMateri(materi)
                binding.tvEmpty.isVisible = materi.isEmpty()
            } catch (e: Exception) {
                if (_binding != null) {
                    Toast.makeText(
                        requireContext(),
                        "Gagal memuat daftar materi",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun confirmDelete(materi: Materi) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus materi")
            .setMessage("Hapus materi '${materi.judul}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.service.deleteMateri(
                            RetrofitClient.API_KEY, "eq.${materi.id}"
                        )
                        if (response.isSuccessful) loadMateri()
                        else Toast.makeText(
                            requireContext(),
                            "Gagal: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    } catch (e: Exception) {
                        Toast.makeText(
                            requireContext(),
                            "Koneksi gagal", Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }.show()
    }

    override fun onDestroyView() {
        binding.rvMateri.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
