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
import com.example.mybusyfish.RecommendFragment
import com.example.mybusyfish.databinding.FragmentLocationBinding
import com.example.mybusyfish.model.Goods
import com.google.android.material.tabs.TabLayoutMediator

class LocationFragment: Fragment() {
    private lateinit var binding: FragmentLocationBinding
    val goodsList: MutableList<Goods> = mutableListOf()
    val locationList: MutableList<LocationParentAdapter.LocationItem> = mutableListOf()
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
        initGoodsList()
        val recyclerView = binding.locationParentRv
        recyclerView.apply {
            adapter = LocationParentAdapter(locationList, this@LocationFragment)
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            isNestedScrollingEnabled = false
        }
    }

    fun initGoodsList() {
        locationList.apply {
            add(LocationParentAdapter.LocationItem.locationBar)
            repeat(2) {
                add(
                    LocationParentAdapter.LocationItem.goodsItem(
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
                    LocationParentAdapter.LocationItem.goodsItem(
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
                    LocationParentAdapter.LocationItem.goodsItem(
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
                    LocationParentAdapter.LocationItem.goodsItem(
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
                    LocationParentAdapter.LocationItem.goodsItem(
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
                    LocationParentAdapter.LocationItem.goodsItem(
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
