package com.example.mybusyfish

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentLocationBinding
import com.google.android.material.tabs.TabLayoutMediator

class LocationFragment: Fragment() {
    private lateinit var binding: FragmentLocationBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLocationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.locationViewpager2.getChildAt(0).setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            false
        }
        val fragmentList: List<Fragment> = listOf(LocationBanner1Fragment(), LocationBanner2Fragment())
        val adapter: RecommendViewPagerAdapter = RecommendViewPagerAdapter(this, fragmentList)
        binding.locationViewpager2.adapter = adapter
        binding.indicator.setViewPager(binding.locationViewpager2)
        initBaseView()
    }

    fun initBaseView() {
        val baseUrl = "file:///android_asset/"
        val dijiamenpiaoUrl = "${baseUrl}dijiamenpiao.jpg"
        val youhui1Url = "${baseUrl}youhuigoods1.jpg"
        val boyajuexianUrl = "${baseUrl}boyajuexian.jpg"
        Glide.with(this)
            .load(dijiamenpiaoUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icDijiamenpiao.width, binding.icDijiamenpiao.height)
            .centerCrop()
            .into(binding.icDijiamenpiao)

        Glide.with(this)
            .load(boyajuexianUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui2)
    }
}
