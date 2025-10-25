package com.example.mybusyfish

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
import com.example.mybusyfish.databinding.LocationTopBinding
import com.example.mybusyfish.databinding.RecommendBarBinding
import com.example.mybusyfish.databinding.RecommendItemLayoutBinding
import com.example.mybusyfish.model.Goods

class LocationParentAdapter(val items: List<LocationItem>, val fragment: LocationFragment): RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    sealed class LocationItem {
        object locationBar: LocationItem()
        data class goodsItem(val goods: Goods) : LocationItem()
    }

    companion object {
        const val TYPE_HEADER = 0
        const val TYPE_GOODS = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (val item = items[position]) {
            is LocationItem.locationBar -> TYPE_HEADER
            else -> TYPE_GOODS
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when(viewType) {
            TYPE_HEADER -> HeaderVH(LocationTopBinding.inflate(inflater, parent, false))
            else -> GoodsVH(RecommendItemLayoutBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (val item = items[position]) {
            is LocationItem.goodsItem -> initGoodsList((holder as LocationParentAdapter.GoodsVH).binding, item.goods)
            else -> initBaseView((holder as LocationParentAdapter.HeaderVH).binding)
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

    fun initBaseView(binding: LocationTopBinding) {
        val context = binding.root.context
        val baseUrl = "file:///android_asset/"
        val dijiamenpiaoUrl = "${baseUrl}dijiamenpiao.jpg"
        val youhui1Url = "${baseUrl}youhuigoods1.jpg"
        val boyajuexianUrl = "${baseUrl}boyajuexian.jpg"
        val maidonglaoUrl = Uri.parse("${baseUrl}maidanglao.jpg")
        val kaorouUrl = Uri.parse("${baseUrl}kaorou.jpg")
        Glide.with(context)
            .load(dijiamenpiaoUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icDijiamenpiao.width, binding.icDijiamenpiao.height)
            .centerCrop()
            .into(binding.icDijiamenpiao)

        Glide.with(context)
            .load(youhui1Url)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui1)

        Glide.with(context)
            .load(boyajuexianUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui2)

        Glide.with(context)
            .load(maidonglaoUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui3)

        Glide.with(context)
            .load(kaorouUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .override(binding.icYouhui1.width, binding.icYouhui1.height)
            .centerCrop()
            .into(binding.icYouhui4)

        binding.locationViewpager2.getChildAt(0).setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            false
        }
        val fragmentList: List<Fragment> = listOf(LocationBanner1Fragment(), LocationBanner2Fragment())
        val adapter: RecommendViewPagerAdapter = RecommendViewPagerAdapter(fragment, fragmentList)
        binding.locationViewpager2.adapter = adapter
        binding.indicator.setViewPager(binding.locationViewpager2)
        binding.locationViewpager2.getChildAt(0).setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            false
        }
    }

    fun initGoodsList(binding: RecommendItemLayoutBinding, goods: Goods) {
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
            .thumbnail(0.25f) // 先加载低清图
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.icGoods)

        Glide.with(context)
            .load(Uri.parse("file:///android_asset/${goods.avatarName}"))
            .circleCrop()
            .thumbnail(0.25f) // 先加载低清图
            .error(R.drawable.morentouxiang)
            .into(binding.avatar)
    }

    class HeaderVH(val binding: LocationTopBinding): RecyclerView.ViewHolder(binding.root)
    class GoodsVH(val binding: RecommendItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)

}