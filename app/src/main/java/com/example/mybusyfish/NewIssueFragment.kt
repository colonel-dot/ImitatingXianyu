package com.example.mybusyfish

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.PopupWindow
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.mybusyfish.databinding.FragmentNewissueBinding
import com.example.mybusyfish.model.Goods
import jp.wasabeef.recyclerview.animators.ScaleInAnimator
import jp.wasabeef.recyclerview.animators.SlideInLeftAnimator
import jp.wasabeef.recyclerview.animators.SlideInUpAnimator


class NewIssueFragment : Fragment() {
    private lateinit var binding: FragmentNewissueBinding
    private lateinit var popupWindow: PopupWindow
    private lateinit var listView: ListView
    private lateinit var popupView: View
    private val goodsList : MutableList<Goods> = mutableListOf()
    private val creditOptions = listOf("信用优秀", "信用极好")
    private val timeOptions = listOf("12小时内", "24小时内", "2天内", "3天内")
    private val moreOptions = listOf("包邮", "全新", "七天无理由")
    private lateinit var recyclerViewAdapter: GoodsRecyclerViewAdapter
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNewissueBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        popupView = layoutInflater.inflate(R.layout.xinfa_filter_list, null)
        popupWindow = PopupWindow(popupView, LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            true)
        listView = popupView.findViewById<ListView>(R.id.filter_condition)
        popupWindow.isOutsideTouchable = true
        popupWindow.setOnDismissListener {
            dimBackground(1.0f)
        }
        binding.newissueFilter.gerenxianzhiLayout.setOnClickListener { showMenu(it, moreOptions, "个人闲置")  }
        binding.newissueFilter.gengduoLayout.setOnClickListener { showMenu(it, moreOptions, "更多")  }
        binding.newissueFilter.xinyongyouxiuLayout.setOnClickListener { showMenu(it, creditOptions, "卖家信用")  }
        binding.newissueFilter.fabushijianLayout.setOnClickListener { showMenu(it, timeOptions, "发布时间") }
        initGoodsList()
        recyclerViewAdapter = GoodsRecyclerViewAdapter(goodsList)

        binding.newissueRecyclerView.adapter = recyclerViewAdapter
        (binding.newissueRecyclerView.itemAnimator as? androidx.recyclerview.widget.SimpleItemAnimator)?.supportsChangeAnimations = true
        binding.newissueRecyclerView.layoutManager = StaggeredGridLayoutManager(2,
            StaggeredGridLayoutManager.VERTICAL)
    }

    private fun showMenu(anchor: View, options: List<String>, type: String) {
        dimBackground(0.8f)  // 背景半透明

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, options)
        listView.adapter = adapter
        binding.newissueRecyclerView.itemAnimator = ScaleInAnimator()
        listView.setOnItemClickListener { _, _, position, _ ->
            // 只有在这里点击了某个选项时，才执行逻辑

            // 👉 根据选项执行对应操作（举例）
            goodsList.add(2,
                Goods(
                    "科迪亚克岛棕熊gk",
                    1800f,
                    59,
                    "zongxiong.jpg",
                    "齐马",
                    "qima.jpg",
                    false,
                    baoyou = true
                )
            )
            recyclerViewAdapter.notifyItemInserted(2)
            binding.newissueRecyclerView.scrollToPosition(2)
            popupWindow.dismiss()
        }

        // popupWindow 显示逻辑
        if (popupWindow.isShowing) {
            popupWindow.dismiss()
            return
        }

        popupWindow.showAsDropDown(anchor)

        // 👉 显示时：高亮颜色
        when (type) {
            "个人闲置" -> binding.newissueFilter.gerenxianzhi.setBackgroundColor(Color.parseColor("#FFFF00"))
            "更多" -> binding.newissueFilter.gengduoSmallLayout.setBackgroundColor(Color.parseColor("#FFFF00"))
            "卖家信用" -> binding.newissueFilter.xinyongyouxiuSmallLayout.setBackgroundColor(Color.parseColor("#FFFF00"))
            "发布时间" -> binding.newissueFilter.fabushijianSmallLayout.setBackgroundColor(Color.parseColor("#FFFF00"))
        }

        // 👉 关闭时：自动恢复颜色
        popupWindow.setOnDismissListener {
            when (type) {
                "个人闲置" -> binding.newissueFilter.gerenxianzhi.setBackgroundColor(Color.WHITE)
                "更多" -> binding.newissueFilter.gengduoSmallLayout.setBackgroundColor(Color.WHITE)
                "卖家信用" -> binding.newissueFilter.xinyongyouxiuSmallLayout.setBackgroundColor(Color.WHITE)
                "发布时间" -> binding.newissueFilter.fabushijianSmallLayout.setBackgroundColor(Color.WHITE)
            }
            dimBackground(1f)
        }
    }



    private fun dimBackground(alpha: Float) {
        val lp = requireActivity().window.attributes
        lp.alpha = alpha
        requireActivity().window.attributes = lp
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
