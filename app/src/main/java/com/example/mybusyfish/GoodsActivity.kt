package com.example.mybusyfish

import android.content.Context
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.ActivityGoodsBinding
import com.example.mybusyfish.model.Goods


class GoodsActivity : AppCompatActivity() {
    private lateinit var binding : ActivityGoodsBinding
    private val goodsList: MutableList<Goods> = mutableListOf()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGoodsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initBaseView()
        initGoodsList()
        val recyclerViewAdapter = GoodsRecyclerViewAdapter(goodsList)
        binding.recyclerView.adapter = recyclerViewAdapter
        binding.recyclerView.layoutManager = StaggeredGridLayoutManager(2,
            StaggeredGridLayoutManager.VERTICAL)
        binding.goodsDetailsBar.leftArrow.setOnClickListener { finish() }
    }

    fun initBaseView() {
        Glide.with(this)
            .load(Uri.parse("file:///android_asset/ershisishi.jpg"))
            .placeholder(com.example.mybusyfish.R.drawable.jiazaizhong)
            .error(com.example.mybusyfish.R.drawable.jiazaishibai)
            .override(binding.goodsInfo.icGoods.width, binding.goodsInfo.icGoods.height) // 按实际 ImageView 尺寸压缩
            .centerCrop()
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .thumbnail(0.25f) // 先加载低清图
            .into(binding.goodsInfo.icGoods)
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