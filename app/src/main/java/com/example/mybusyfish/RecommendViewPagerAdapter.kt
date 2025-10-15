package com.example.mybusyfish

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class RecommendViewPagerAdapter(fragment: Fragment, val fragmentList: List<Fragment>): FragmentStateAdapter(fragment) {
    override fun createFragment(position: Int): Fragment {
        return fragmentList.get(position)
    }

    override fun getItemCount(): Int {
        return fragmentList.size
    }
}