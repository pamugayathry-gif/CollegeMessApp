package com.example.project4.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.project4.fragments.DayMenuFragment

/**
 * FragmentStateAdapter for ViewPager2 in MenuFragment.
 * Manages 7 daily menu fragment pages (Monday through Sunday).
 */
class DayPagerAdapter(
    fragmentActivity: FragmentActivity,
    private val daysList: List<String>
) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = daysList.size

    override fun createFragment(position: Int): Fragment {
        return DayMenuFragment.newInstance(daysList[position])
    }
}
