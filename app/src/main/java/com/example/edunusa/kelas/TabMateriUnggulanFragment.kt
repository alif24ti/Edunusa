package com.example.edunusa.kelas

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.edunusa.DetailMateriActivity
import com.example.edunusa.R
import com.example.edunusa.databinding.FragmentTabMateriUnggulanBinding

class TabMateriUnggulanFragment : Fragment() {

    private var _binding: FragmentTabMateriUnggulanBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabMateriUnggulanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Glide.with(this)
            .load("https://images.unsplash.com/photo-1434030216411-0b793f4b4173?w=600&q=80")
            .placeholder(R.drawable.logo_edunusa)
            .error(R.drawable.logo_edunusa)
            .into(binding.imgBannerUnggulan)

        binding.btnMulaiUnggulan.setOnClickListener {
            val intent = Intent(requireContext(), DetailMateriActivity::class.java).apply {
                putExtra("EXTRA_SUBJECT", "Program Unggulan")
                putExtra("EXTRA_MODUL", "Modul Persiapan Ujian")
                putExtra("EXTRA_TITLE", "Kelas Persiapan Ujian & Olimpiade SMP")
                putExtra("EXTRA_DESC", "Program intensif olimpiade dan ujian sekolah dengan 24 modul materi terpadu.")
                putExtra("EXTRA_DURATION", "⏱ 60 Menit")
                putExtra("EXTRA_LEVEL", "SMP Kelas 7-9")
                putExtra("EXTRA_RATING", 5.0)
                putExtra("EXTRA_IMAGE_URL", "https://images.unsplash.com/photo-1434030216411-0b793f4b4173?w=600&q=80")
            }
            startActivity(intent)
        }

        binding.btnKlaimPromo.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Promo Belajar Mandiri berhasil diaktifkan untuk akun kamu!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
