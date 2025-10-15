package com.example.mybusyfish

import android.app.Activity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.mybusyfish.databinding.FragmentRecommendBinding

class RecommendFragment: Fragment() {
    private lateinit var binding: FragmentRecommendBinding

    override fun onResume() {
        super.onResume()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentRecommendBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recommendViewpager2.getChildAt(0).setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            false
        }
        val fragmentList: List<Fragment> = listOf(Banner1Fragment(), Banner2Fragment())
        val adapter: RecommendViewPagerAdapter = RecommendViewPagerAdapter(this, fragmentList)
        binding.recommendViewpager2.adapter = adapter
        binding.indicator.setViewPager(binding.recommendViewpager2)
    }

    override fun onAttach(activity: Activity) {
        super.onAttach(activity)
    }
}