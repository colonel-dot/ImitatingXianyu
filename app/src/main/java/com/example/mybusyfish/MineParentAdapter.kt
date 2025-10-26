package com.example.mybusyfish

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.MineBarBinding
import com.example.mybusyfish.databinding.MineDealBinding
import com.example.mybusyfish.databinding.MineInfoBinding
import com.example.mybusyfish.databinding.RecommendItemLayoutBinding
import com.example.mybusyfish.model.Goods
import com.example.mybusyfish.model.MyBanner

sealed class MineItem {
    object Header : MineItem()
    object Info : MineItem()
    object Deal : MineItem()
    data class GoodsItem(val goods: Goods) : MineItem()
}

class MineParentAdapter(
    private val items: List<MineItem>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val bannerList = listOf(
        MyBanner("TIPS", "你的个人信息待完善", R.drawable.bianji),
        MyBanner("TIPS", "淘宝买的宝贝看看还值多少钱", R.drawable.taobao),
        MyBanner("上新", "你有宝贝落灰啦，快翻新一下卖的更快", R.drawable.gouwu)
    )

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_INFO = 1
        private const val TYPE_DEAL = 2
        private const val TYPE_GOODS = 3
        private const val AUTO_SCROLL_DELAY = 3500L
    }

    override fun getItemViewType(position: Int) = when (items[position]) {
        is MineItem.Header -> TYPE_HEADER
        is MineItem.Info -> TYPE_INFO
        is MineItem.Deal -> TYPE_DEAL
        is MineItem.GoodsItem -> TYPE_GOODS
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_HEADER -> HeaderVH(MineBarBinding.inflate(inflater, parent, false))
            TYPE_INFO -> InfoVH(MineInfoBinding.inflate(inflater, parent, false))
            TYPE_DEAL -> DealVH(MineDealBinding.inflate(inflater, parent, false))
            else -> GoodsVH(RecommendItemLayoutBinding.inflate(inflater, parent, false))
        }
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is MineItem.GoodsItem -> bindGoods((holder as GoodsVH).binding, item.goods)
            is MineItem.Info -> startLunbo(holder as InfoVH) // 仅绑定Info类型时启动轮播
            is MineItem.Deal -> initBaseView(holder as DealVH)
            else -> null
        }
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        val lp = holder.itemView.layoutParams
        if (lp is StaggeredGridLayoutManager.LayoutParams) {
            lp.isFullSpan = when (holder.bindingAdapterPosition) {
                0, 1, 2 -> true
                else -> false
            }
        }
    }

    // 关键修改：InfoVH中存储轮播相关引用，避免重复创建
    class InfoVH(val binding: MineInfoBinding) : RecyclerView.ViewHolder(binding.root) {
        var autoScrollHandler: Handler? = null // 轮播Handler
        var autoScrollRunnable: Runnable? = null // 轮播任务
        var currentPage = 0 // 当前页码（避免局部变量重置）
    }

    class HeaderVH(val binding: MineBarBinding) : RecyclerView.ViewHolder(binding.root)
    class DealVH(val binding: MineDealBinding) : RecyclerView.ViewHolder(binding.root)
    class GoodsVH(val binding: RecommendItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)


    private fun initBaseView(holder: DealVH) {
        Glide.with(holder.binding.root.context)
            .load("file:///android_asset/mine.jpg")
            .override(holder.binding.mineActivity.width, holder.binding.mineActivity.height)
            .thumbnail(0.25f)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.binding.mineActivity)
    }

    // ------- 轮播图核心逻辑（修复重复调用问题） -------
    private fun startLunbo(holder: InfoVH) {
        val viewPager = holder.binding.mineViewpager2

        // 1. 先销毁旧任务：避免onBind重复调用导致多个任务堆积
        holder.autoScrollHandler?.removeCallbacks(holder.autoScrollRunnable ?: return)

        // 2. 初始化新Handler（绑定主线程Looper）
        holder.autoScrollHandler = Handler(Looper.getMainLooper())

        // 3. 初始化轮播任务（使用holder成员变量存储，确保引用唯一）
        holder.autoScrollRunnable = object : Runnable {
            override fun run() {
                holder.currentPage++ // 使用holder的页码，避免局部变量重置
                viewPager.setCurrentItem(holder.currentPage, true)
                // 循环执行：用holder的Handler和Runnable，确保引用一致
                holder.autoScrollHandler?.postDelayed(this, AUTO_SCROLL_DELAY)
            }
        }

        // 4. 仅首次设置Adapter（避免重复设置导致轮播重置）
        if (viewPager.adapter == null) {
            viewPager.adapter = MineBannerAdapter(bannerList)
            // 初始页码设为Int.MAX_VALUE/2：实现"无限轮播"（向左滑动不空白）
            holder.currentPage = Int.MAX_VALUE / 2
            viewPager.setCurrentItem(holder.currentPage, false) // false：初始切换无动画

            // 监听页码变化：更新holder的currentPage（避免任务与实际页码不一致）
            viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    holder.currentPage = position
                }
            })
        }
        // 5. 启动新轮播任务（此时旧任务已销毁，仅一个任务运行）
        holder.autoScrollHandler?.postDelayed(holder.autoScrollRunnable ?: return, AUTO_SCROLL_DELAY)

        // 6. 触摸交互：暂停/恢复轮播（使用holder的任务引用）
        viewPager.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE ->
                    holder.autoScrollHandler?.removeCallbacks(holder.autoScrollRunnable ?: return@setOnTouchListener false)
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL ->
                    holder.autoScrollHandler?.postDelayed(holder.autoScrollRunnable ?: return@setOnTouchListener false, AUTO_SCROLL_DELAY)
            }
            false // 不消费触摸事件，保证ViewPager正常滑动
        }
    }
    // ------- 商品绑定逻辑（无修改） -------
    private fun bindGoods(binding: RecommendItemLayoutBinding, goods: Goods) {
        val context = binding.root.context

        binding.userName.text = goods.userName
        binding.price.text = "￥${goods.price}"
        binding.goodsName.text = goods.name
        binding.peopleWant.text = "${goods.peopleWant}人想要"

        binding.credit.visibility = if (goods.credict == false) View.GONE else View.VISIBLE
        if (goods.type != "square") {
            binding.dianzan.visibility = View.GONE
            binding.dianzanCnt.visibility = View.GONE
        } else {
            binding.peopleWant.visibility = View.GONE
            binding.price.setTextColor(Color.parseColor("#FF000000"))
        }
        binding.baoyou.visibility = if (goods.baoyou == false) View.GONE else View.VISIBLE
        if (goods.addition.isNullOrEmpty()) {
            binding.additionInfo.visibility = View.GONE
        } else {
            binding.additionInfoText.text = goods.addition
        }

        binding.root.setOnClickListener {
            context.startActivity(Intent(context, GoodsActivity::class.java))
        }



        Glide.with(context)
            .load(Uri.parse("file:///android_asset/${goods.imageName}"))
            .placeholder(R.drawable.jiazaizhong)
            .error(R.drawable.jiazaishibai)
            .centerCrop()
            .override(170, 185)
            .thumbnail(0.25f) // 先加载低清图
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.icGoods)

        Glide.with(context)
            .load(Uri.parse("file:///android_asset/${goods.avatarName}"))
            .circleCrop()
            .override(13, 13)
            .error(R.drawable.morentouxiang)
            .thumbnail(0.25f) // 先加载低清图
            .into(binding.avatar)
    }

    // 关键补充：ViewHolder销毁时移除轮播任务，避免内存泄漏
    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)
        // 仅处理InfoVH：当轮播Item滑出屏幕时，停止任务
        if (holder is InfoVH) {
            holder.autoScrollHandler?.removeCallbacks(holder.autoScrollRunnable ?: return)
            // 清空引用，帮助GC回收（避免Handler持有ViewHolder导致内存泄漏）
            holder.autoScrollHandler = null
            holder.autoScrollRunnable = null
        }

        // 保留原有的StaggeredGridLayoutManager全屏逻辑
        val lp = holder.itemView.layoutParams
        if (lp is StaggeredGridLayoutManager.LayoutParams) {
            lp.isFullSpan = when (holder.bindingAdapterPosition) {
                0, 1, 2 -> true
                else -> false
            }
        }
    }
}