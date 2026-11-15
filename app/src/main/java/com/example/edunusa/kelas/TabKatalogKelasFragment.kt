package com.example.edunusa.kelas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.edunusa.databinding.FragmentTabKatalogKelasBinding

class TabKatalogKelasFragment : Fragment() {

    private var _binding: FragmentTabKatalogKelasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabKatalogKelasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvKelasMateri.layoutManager = GridLayoutManager(requireContext(), 2)

        val kelasList = listOf(
            KelasProductModel(
                name = "Aljabar & Geometri",
                category = "Matematika",
                moduleInfo = "18 Modul • 12 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1509228468518-180dd4864904?w=600&q=80"
            ),
            KelasProductModel(
                name = "Tata Bahasa & Cerpen",
                category = "Bahasa Indonesia",
                moduleInfo = "14 Modul • 10 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?w=600&q=80"
            ),
            KelasProductModel(
                name = "Ekosistem & Sel Biologi",
                category = "IPA Terpadu",
                moduleInfo = "22 Modul • 16 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1532094349884-543bc11b234d?w=600&q=80"
            ),
            KelasProductModel(
                name = "Grammar & Conversation",
                category = "Bahasa Inggris",
                moduleInfo = "16 Modul • 12 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1546410531-bb4caa6b424d?w=600&q=80"
            ),
            KelasProductModel(
                name = "Sejarah & Kenampakan Bumi",
                category = "IPS Terpadu",
                moduleInfo = "12 Modul • 8 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1461360370896-922624d12aa1?w=600&q=80"
            ),
            KelasProductModel(
                name = "Algoritma & Pemrograman",
                category = "Informatika",
                moduleInfo = "10 Modul • 8 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=600&q=80"
            ),
            KelasProductModel(
                name = "Kebugaran & Atletik",
                category = "PJOK",
                moduleInfo = "8 Modul • 6 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1517838277536-f5f99be501cd?w=600&q=80"
            ),
            KelasProductModel(
                name = "Seni Rupa & Kriya Nusantara",
                category = "Seni Budaya",
                moduleInfo = "10 Modul • 6 Kuis",
                imageUrl = "https://images.unsplash.com/photo-1579783900882-c0d3dad7b119?w=600&q=80"
            )
        )

        val adapter = KelasGridAdapter(requireContext(), kelasList)
        binding.rvKelasMateri.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
