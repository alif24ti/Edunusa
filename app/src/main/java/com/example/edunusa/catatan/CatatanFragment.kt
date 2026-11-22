package com.example.edunusa.catatan

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.edunusa.BaseActivity
import com.example.edunusa.LoginActivity
import com.example.edunusa.R
import com.example.edunusa.data.AppDatabase
import com.example.edunusa.data.entity.CatatanEntity
import com.example.edunusa.databinding.FragmentCatatanBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class CatatanFragment : Fragment() {

    private var _binding: FragmentCatatanBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatatanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getInstance(requireContext())

        binding.btnNavNotif.setOnClickListener {
            (activity as? BaseActivity)?.pindahTab(R.id.progres)
        }
        binding.btnNavProfile.setOnClickListener {
            (activity as? BaseActivity)?.pindahTab(R.id.profil)
        }
        binding.btnNavLogout.setOnClickListener {
            showLogoutDialog()
        }

        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())

        binding.fabAddNote.setOnClickListener {
            val intent = Intent(requireContext(), CatatanFormActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) {
            fetchNotes()
        }
    }

    private fun fetchNotes() {
        viewLifecycleOwner.lifecycleScope.launch {
            val notes = db.catatanDao().getAll()
            if (_binding != null) {
                binding.rvNotes.adapter = CatatanAdapter(notes) { note ->
                    deleteNote(note)
                }
                binding.tvEmptyState.visibility = if (notes.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    private fun deleteNote(note: CatatanEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            db.catatanDao().delete(note)
            Toast.makeText(requireContext(), "Catatan berhasil dihapus", Toast.LENGTH_SHORT).show()
            fetchNotes()
        }
    }

    private fun showLogoutDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Konfirmasi Keluar")
            .setMessage("Apakah Anda yakin ingin keluar dari akun EduNusa?")
            .setPositiveButton("Keluar") { dialog, _ ->
                val sharedPref = requireActivity().getSharedPreferences("user_pref", Context.MODE_PRIVATE)
                sharedPref.edit().clear().apply()
                Toast.makeText(requireContext(), "Berhasil keluar dari akun", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
                val intent = Intent(requireContext(), LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
                requireActivity().finish()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
    }

    override fun onDestroyView() {
        _binding?.rvNotes?.adapter = null
        super.onDestroyView()
        _binding = null
    }
}
