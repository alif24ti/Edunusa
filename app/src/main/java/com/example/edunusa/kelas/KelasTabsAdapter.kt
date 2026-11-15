package com.example.edunusa.kelas

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class KelasTabsAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> TabKatalogKelasFragment()
            1 -> TabMateriUnggulanFragment()
            2 -> TabJadwalKelasFragment()
            else -> throw IllegalStateException("Posisi tidak valid")
        }
    }
}
