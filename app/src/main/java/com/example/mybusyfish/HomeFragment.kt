package com.example.mybusyfish

import android.app.Activity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.mybusyfish.databinding.HomeFragmentBinding
import com.google.android.material.tabs.TabLayoutMediator

class HomeFragment : Fragment() {
    private lateinit var binding: HomeFragmentBinding
    private val titlesList = listOf<String>("关注", "推荐", "广场", "新发")
    override fun onResume() {
        super.onResume()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = HomeFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val fragmentList: List<Fragment> = listOf(FollowFragment(), RecommendFragment(), SquareFragment(),
            NewIssueFragment())
        val adapter: HomeViewPagerAdapter = HomeViewPagerAdapter(this, fragmentList)
        binding.homeViewpager2.adapter = adapter
        binding.homeViewpager2.setCurrentItem(1, false)
        TabLayoutMediator(binding.homeTab, binding.homeViewpager2) {
                tab, position -> tab.text = titlesList[position]
        }.attach()
    }
}