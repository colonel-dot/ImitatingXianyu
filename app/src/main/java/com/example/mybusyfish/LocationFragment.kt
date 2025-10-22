package com.example.mybusyfish

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentLocationBinding
import com.example.mybusyfish.model.Goods
import com.google.android.material.tabs.TabLayoutMediator

class LocationFragment: Fragment() {
    private lateinit var binding: FragmentLocationBinding
    val goodsList: MutableList<Goods> = mutableListOf()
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
        initGoodsList()
        initBaseView()
        val recyclerViewAdapter = GoodsRecyclerViewAdapter(goodsList)
        binding.goodsRecyclerView.adapter = recyclerViewAdapter
        binding.goodsRecyclerView.layoutManager = StaggeredGridLayoutManager(2,
            StaggeredGridLayoutManager.VERTICAL)
    }

    fun initBaseView() {
        val baseUrl = "file:///android_asset/"
        val dijiamenpiaoUrl = "${baseUrl}dijiamenpiao.jpg"
        val youhui1Url = "${baseUrl}youhuigoods1.jpg"
        val boyajuexianUrl = "${baseUrl}boyajuexian.jpg"
        val maidonglaoUrl = Uri.parse("${baseUrl}maidanglao.jpg")
        val kaorouUrl = Uri.parse("${baseUrl}kaorou.jpg")
        Glide.with(this)
            .load(dijiamenpiaoUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icDijiamenpiao.width, binding.icDijiamenpiao.height)
            .centerCrop()
            .into(binding.icDijiamenpiao)

        Glide.with(this)
            .load(youhui1Url)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui1)

        Glide.with(this)
            .load(boyajuexianUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui2)

        Glide.with(this)
            .load(maidonglaoUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui3)

        Glide.with(this)
            .load(kaorouUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui4)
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
