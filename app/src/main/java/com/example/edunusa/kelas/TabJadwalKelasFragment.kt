package com.example.edunusa.kelas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.edunusa.databinding.FragmentTabJadwalKelasBinding

class TabJadwalKelasFragment : Fragment() {

    private var _binding: FragmentTabJadwalKelasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabJadwalKelasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnTanyaGuru.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Fitur Tanya Guru terbuka! Silakan kirimkan foto pertanyaan kamu.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
