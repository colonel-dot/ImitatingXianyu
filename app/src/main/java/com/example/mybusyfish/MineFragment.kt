// MineFragment.kt
package com.example.mybusyfish

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.mybusyfish.databinding.FragmentMineBinding
import com.example.mybusyfish.model.Goods

class MineFragment : Fragment() {
    private lateinit var binding: FragmentMineBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 构造页面项：头部、信息、交易、商品列表
        val items = mutableListOf<MineItem>().apply {
            add(MineItem.Header)
            add(MineItem.Info)
            add(MineItem.Deal)

            repeat(2){
                add(
                    MineItem.GoodsItem(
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
                    MineItem.GoodsItem(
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
                    MineItem.GoodsItem(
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
                    MineItem.GoodsItem(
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
                    MineItem.GoodsItem(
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
                    MineItem.GoodsItem(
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
        // 配置RecyclerView
        binding.mineParentRv.apply {
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            adapter = MineParentAdapter(items)
            isNestedScrollingEnabled = false
        }
    }
}
