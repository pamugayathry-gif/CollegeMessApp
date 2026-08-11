package com.example.project4.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.project4.adapter.DayPagerAdapter
import com.example.project4.databinding.FragmentMenuBinding
import com.google.android.material.tabs.TabLayoutMediator

/**
 * MenuFragment manages the swipable Weekly Menu using ViewPager2 + TabLayout + TabLayoutMediator.
 */
class MenuFragment : Fragment() {

    private var _binding: FragmentMenuBinding? = null
    private val binding get() = _binding!!

    private val daysList = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    private val tabTitles = listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pagerAdapter = DayPagerAdapter(requireActivity(), daysList)
        binding.viewPagerMenu.adapter = pagerAdapter

        // Bind TabLayout with ViewPager2 using TabLayoutMediator
        TabLayoutMediator(binding.tabLayoutDays, binding.viewPagerMenu) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }

    /**
     * Helper method to programmatically select a specific day tab (e.g. from Navigation Drawer).
     */
    fun selectDay(dayIndex: Int) {
        if (dayIndex in daysList.indices) {
            binding.viewPagerMenu.currentItem = dayIndex
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
