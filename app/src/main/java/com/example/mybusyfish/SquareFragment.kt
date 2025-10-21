package com.example.mybusyfish

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentSquareBinding
import com.example.mybusyfish.model.Goods
import com.google.android.material.badge.BadgeDrawable

class SquareFragment: Fragment() {
    private lateinit var binding: FragmentSquareBinding
    private val goodsList : MutableList<Goods> = mutableListOf()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSquareBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val fragmentList: List<Fragment> = listOf(Banner1Fragment(), Banner2Fragment())
        val adapter: RecommendViewPagerAdapter = RecommendViewPagerAdapter(this, fragmentList)
        initGoodsList()
        val recyclerViewAdapter = GoodsRecyclerViewAdapter(goodsList)
        binding.recommendRecyclerview.adapter = recyclerViewAdapter
        binding.recommendRecyclerview.layoutManager = StaggeredGridLayoutManager(2,
            StaggeredGridLayoutManager.VERTICAL)
    }

    fun initGoodsList() {
        repeat(2){
            goodsList.add(
                Goods(
                    "边牧宝宝找新家，43天了，体重4斤，齐背正开脸",
                    180f,
                    7,
                    "bianmu.jpg",
                    "高雪芹",
                    "guangchangtouxiang1.jpg",
                    false,
                    baoyou = false,
                    type = "square",
                    dianzanCnt = 22
                )
            )


            goodsList.add(
                Goods(
                    "哥莫拉，仿真玩具急出",
                    180f,
                    7,
                    "gemola.jpg",
                    "高雪芹",
                    "guangchangtouxiang2.jpg",
                    false,
                    baoyou = false,
                    type = "square",
                    dianzanCnt = 66
                )
            )


            goodsList.add(Goods("oppopadair2代,", 640f, 9, "pad.jpg", "蒿擎天", "haorunyuan.jpg", dianzanCnt = 9, type = "square"))
            goodsList.add(
                Goods(
                    "小米手环8，标准版,功能完整",
                    82f,
                    11,
                    "shouhuan.jpg",
                    "雪魔头",
                    "lijiaxue.jpg",
                    false,
                    type = "square",
                    dianzanCnt = 22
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
                    false,
                    type = "square",
                    dianzanCnt = 11
                )
            )
            goodsList.add(
                Goods(
                    "二十四史一套全的，有点笔记痕迹，光明日报出版社",
                    180f,
                    7,
                    "ershisishi.jpg",
                    "高雪芹",
                    "makongduo.jpg",
                    false,
                    baoyou = false,
                    type = "square",
                    dianzanCnt = 18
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
                    false,
                    type = "square",
                    dianzanCnt = 17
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
                    baoyou = false,
                    type = "square" ,
                    dianzanCnt = 37
                )
            )
        }
    }
}