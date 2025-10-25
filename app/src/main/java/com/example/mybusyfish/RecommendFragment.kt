package com.example.mybusyfish

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentRecommendBinding
import com.example.mybusyfish.model.Goods
import com.google.android.material.badge.BadgeDrawable
import com.google.android.material.badge.BadgeUtils
import kotlin.math.abs


class RecommendFragment: Fragment() {
    private lateinit var binding: FragmentRecommendBinding
    private val goodsList: MutableList<Goods> = mutableListOf()
    private var initialX = 0f
    private var initialY = 0f
    private val recommendList: MutableList<RecommendItem> = mutableListOf()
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
        val recyclerView = binding.recommendParentRv
        initGoodsList()
        val touchSlop = ViewConfiguration.get(requireContext()).scaledTouchSlop
        val viewPager = (requireParentFragment().view
            ?.findViewById<ViewPager2>(R.id.home_viewpager2))
        recyclerView.apply {
            adapter = HomeRecommendParentAdapter(recommendList, this@RecommendFragment)
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            isNestedScrollingEnabled = false




            setOnTouchListener { _, ev ->
                val parentVp = requireParentFragment().requireView()
                    .findViewById<ViewPager2>(R.id.home_viewpager2)

                when (ev.action) {
                    MotionEvent.ACTION_DOWN -> {
                        initialX = ev.x
                        initialY = ev.y
                        parentVp.requestDisallowInterceptTouchEvent(true)
                    }

                    MotionEvent.ACTION_MOVE -> {
                        val dx = ev.x - initialX
                        val dy = ev.y - initialY

                        val absDx = kotlin.math.abs(dx)
                        val absDy = kotlin.math.abs(dy)

                        // 计算滑动角度
                        val angle = Math.toDegrees(kotlin.math.atan2(absDy, absDx).toDouble())

                        if (absDx > touchSlop || absDy > touchSlop) {
                            if (angle < 45) {
                                // 水平滑动 → 允许翻页
                                parentVp.requestDisallowInterceptTouchEvent(false)
                            } else {
                                // 垂直滑动 → RecyclerView 拿事件
                                parentVp.requestDisallowInterceptTouchEvent(true)
                            }
                        }
                    }
                }
                false
            }

        }
    }


    fun initGoodsList() {
        recommendList.apply {
            add(RecommendItem.RecommendBar)
            repeat(2) {
                add(
                    RecommendItem.GoodsItem(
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
                )
                add(
                    RecommendItem.GoodsItem(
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
                )
                add(
                    RecommendItem.GoodsItem(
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
                )
                add(
                    RecommendItem.GoodsItem(
                        Goods(
                            "oppopadair2代",
                            640f,
                            9,
                            "pad.jpg",
                            "蒿擎天",
                            "haorunyuan.jpg"
                        )
                    )
                )
                add(
                    RecommendItem.GoodsItem(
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
                )
                add(
                    RecommendItem.GoodsItem(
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
                )
            }
        }


    }
}