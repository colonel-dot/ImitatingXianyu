package com.example.mybusyfish

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentRecommendBinding
import com.example.mybusyfish.model.Goods
import com.google.android.material.badge.BadgeDrawable
import com.google.android.material.badge.BadgeUtils


class RecommendFragment: Fragment() {
    private lateinit var binding: FragmentRecommendBinding
    private val goodsList: MutableList<Goods> = mutableListOf()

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
        initBaseView()
        initGoodsList()
        val recyclerViewAdapter = GoodsRecyclerViewAdapter(goodsList)
        binding.recommendRecyclerview.adapter = recyclerViewAdapter
        binding.recommendRecyclerview.layoutManager = StaggeredGridLayoutManager(2,
            StaggeredGridLayoutManager.VERTICAL)
    }

    fun initBaseView(){
        val baseUrl = "file:///android_asset/"
        val eyushanUrl = Uri.parse("${baseUrl}eyushan.jpg")
        val sunwukongUrl = Uri.parse("${baseUrl}sunwukong.jpg")
        val xiaomabaoliUrl = Uri.parse("${baseUrl}xiaomabaoli.jpg")
        val goodsBianmuUrl = Uri.parse("${baseUrl}bianmu.jpg")
        Glide.with(this)
            .load(eyushanUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.eyushan.width, binding.eyushan.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.eyushan)
        Glide.with(this)
            .load(sunwukongUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.icSunwukong.width, binding.icSunwukong.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.icSunwukong)

        Glide.with(this)
            .load(xiaomabaoliUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.icXiaomabaoli.width, binding.icXiaomabaoli.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.icXiaomabaoli)

        val badge = BadgeDrawable.create(requireContext())

        badge.isVisible = true
    }

    fun initGoodsList() {
        repeat(2){
            goodsList.add(
                Goods(
                    "二十四史一套全的，有点笔记痕迹，光明日报出版社",
                    180f,
                    7,
                    "ershisishi.jpg",
                    "高雪芹",
                    "makongduo.jpg",
                    false,
                    "古籍控的终极梦想",
                    true
                )
            )
            goodsList.add(
                Goods(
                    "【清仓处理】全新未使用",
                    22.66f,
                    228,
                    "nailong.jpg",
                    "刘组长",
                    "liuyaoheng.jpg",
                    true,
                    baoyou = false
                )
            )
            goodsList.add(
                Goods(
                    "康比特锌镁肌酸100g",
                    22.30f,
                    1277,
                    "jisuan.jpg",
                    "于瓦辛格",
                    "yuhao.jpg",
                    false,
                    "健身大佬的秘密藏货",
                    baoyou = true
                )
            )
            goodsList.add(Goods("oppopadair2代,", 640f, 9, "pad.jpg", "蒿擎天", "haorunyuan.jpg"))
            goodsList.add(
                Goods(
                    "小米手环8，标准版,功能完整",
                    82f,
                    11,
                    "shouhuan.jpg",
                    "雪魔头",
                    "lijiaxue.jpg",
                    true
                )
            )
            goodsList.add(
                Goods(
                    "必备青春疼痛文学",
                    20f,
                    39,
                    "xiaoshuo.jpg",
                    "徐某空",
                    "xuzhaoru.jpg",
                    true
                )
            )
        }
    }
}