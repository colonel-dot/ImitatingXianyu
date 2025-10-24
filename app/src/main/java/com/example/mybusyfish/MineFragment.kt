package com.example.mybusyfish

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.example.mybusyfish.databinding.FragmentMineBinding
import com.example.mybusyfish.model.MyBanner
import android.view.MotionEvent
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.model.Goods

class MineFragment: Fragment() {
    lateinit var binding: FragmentMineBinding
    lateinit var viewPager: ViewPager2
    val bannerList: MutableList<MyBanner> = mutableListOf()
    private var currentPage = 0
    private val autoScrollDelay = 3500L
    private val handler = Handler(Looper.getMainLooper())
    private lateinit var autoScrollRunnable: Runnable
    private val goodsList: MutableList<Goods> = mutableListOf()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initBannerList()
        viewPager = binding.mineViewpager2
        setupViewPager()
        startAutoScroll()
        initGoodsList()
        val recyclerViewAdapter = GoodsRecyclerViewAdapter(goodsList)
        binding.mineRecyclerView.isNestedScrollingEnabled = false

        binding.mineRecyclerView.adapter = recyclerViewAdapter
        binding.mineRecyclerView.layoutManager = StaggeredGridLayoutManager(2,
            StaggeredGridLayoutManager.VERTICAL)
        val baseUrl = "file:///android_asset/"
        val mineActivityUrl = "${baseUrl}mine.jpg"
        Glide.with(this)
            .load(mineActivityUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.mineActivity.width, binding.mineActivity.height)
            .into(binding.mineActivity)
    }

    private fun initBannerList() {
        bannerList.add(MyBanner("TIPS", "你的个人信息待完善", R.drawable.bianji))
        bannerList.add(MyBanner("TIPS", "淘宝买的宝贝看看还值多少钱", R.drawable.taobao))
        bannerList.add(MyBanner("上新", "你有宝贝落灰啦，快翻新一下卖的更快", R.drawable.gouwu))
    }

    private fun setupViewPager() {
        val adapter = MineBannerAdapter(bannerList)
        viewPager.adapter = adapter
        viewPager.setCurrentItem(Int.MAX_VALUE / 2, false)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                currentPage = position
            }
        })
    }

    private fun startAutoScroll() {
        autoScrollRunnable = object : Runnable {
            override fun run() {
                currentPage++
                viewPager.setCurrentItem(currentPage, true)
                handler.postDelayed(this, autoScrollDelay)
            }
        }
        handler.postDelayed(autoScrollRunnable, autoScrollDelay)

        // 触摸时暂停自动轮播
        viewPager.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                    handler.removeCallbacks(autoScrollRunnable)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    handler.postDelayed(autoScrollRunnable, autoScrollDelay)
                }
            }
            false
        }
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