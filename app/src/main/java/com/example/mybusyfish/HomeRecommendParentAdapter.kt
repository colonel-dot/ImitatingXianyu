package com.example.mybusyfish

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.mybusyfish.databinding.RecommendBarBinding
import com.example.mybusyfish.databinding.RecommendItemLayoutBinding
import com.example.mybusyfish.model.Goods

sealed class RecommendItem {
    object RecommendBar : RecommendItem()
    data class GoodsItem(val goods: Goods) : RecommendItem()
}

class HomeRecommendParentAdapter(private val items: List<RecommendItem>, val fragment: Fragment): RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_BAR = 0
        private const val TYPE_GOODS = 1
    }

    override fun getItemViewType(position: Int) = when(items[position]) {
        is RecommendItem.RecommendBar -> TYPE_BAR
        else -> TYPE_GOODS
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_BAR -> BarVH(RecommendBarBinding.inflate(inflater, parent, false))
            else -> GoodsVH(RecommendItemLayoutBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (val item = items[position]) {
            is RecommendItem.RecommendBar -> initBaseView((holder as HomeRecommendParentAdapter.BarVH).binding)
            is RecommendItem.GoodsItem -> bindGoods((holder as HomeRecommendParentAdapter.GoodsVH).binding, item.goods)
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        val lp = holder.itemView.layoutParams
        if (lp is StaggeredGridLayoutManager.LayoutParams) {
            lp.isFullSpan = when (holder.bindingAdapterPosition) {
                0 -> true
                else -> false
            }
        }
    }

    fun initBaseView(binding : RecommendBarBinding) {
        val context = binding.root.context
        val baseUrl = "file:///android_asset/"
        val eyushanUrl = Uri.parse("${baseUrl}eyushan.jpg")
        val sunwukongUrl = Uri.parse("${baseUrl}sunwukong.jpg")
        val xiaomabaoliUrl = Uri.parse("${baseUrl}xiaomabaoli.jpg")
        Glide.with(context)
            .load(eyushanUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .thumbnail(0.25f) // 先加载低清图
            .override(binding.eyushan.width, binding.eyushan.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .apply(RequestOptions.bitmapTransform(RoundedCorners(15)))
            .into(binding.eyushan)
        Glide.with(context)
            .load(sunwukongUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .thumbnail(0.25f) // 先加载低清图
            .override(binding.icSunwukong.width, binding.icSunwukong.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .apply(RequestOptions.bitmapTransform(RoundedCorners(15)))
            .into(binding.icSunwukong)

        Glide.with(context)
            .load(xiaomabaoliUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .thumbnail(0.25f) // 先加载低清图
            .override(binding.icXiaomabaoli.width, binding.icXiaomabaoli.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .apply(RequestOptions.bitmapTransform(RoundedCorners(15)))
            .into(binding.icXiaomabaoli)
        val fragmentList: List<Fragment> = listOf(Banner1Fragment(), Banner2Fragment())
        val adapter: RecommendViewPagerAdapter = RecommendViewPagerAdapter(fragment, fragmentList)
        binding.recommendViewpager2.adapter = adapter
        binding.indicator.setViewPager(binding.recommendViewpager2)
        binding.recommendViewpager2.getChildAt(0).setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            false
        }
    }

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
            .override(dpToPx(context, 170f),
                dpToPx(context, 185f))
            .centerCrop()
            .thumbnail(0.25f) // 先加载低清图
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.icGoods)

        Glide.with(context)
            .load(Uri.parse("file:///android_asset/${goods.avatarName}"))
            .circleCrop()
            .override(dpToPx(context, 13f), dpToPx(context, 13f))
            .thumbnail(0.25f) // 先加载低清图
            .error(R.drawable.morentouxiang)
            .into(binding.avatar)
    }

    fun dpToPx(context: Context, dp: Float): Int {
        return (dp * context.resources.displayMetrics.density).toInt()
    }

    class BarVH(val binding: RecommendBarBinding) : RecyclerView.ViewHolder(binding.root)
    class GoodsVH(val binding: RecommendItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)

}