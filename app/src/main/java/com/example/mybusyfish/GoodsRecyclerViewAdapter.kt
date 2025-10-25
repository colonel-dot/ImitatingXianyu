package com.example.mybusyfish

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat.startActivity
import androidx.core.view.marginStart
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.RecommendItemLayoutBinding
import com.example.mybusyfish.model.Goods
import kotlin.Float

class GoodsRecyclerViewAdapter(private val goodsList: List<Goods>)
    : RecyclerView.Adapter<GoodsRecyclerViewAdapter.ViewHolder>() {

    class ViewHolder (val binding: RecommendItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): GoodsRecyclerViewAdapter.ViewHolder {
        val binding = RecommendItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemViewType(position: Int): Int {
        return super.getItemViewType(position)
    }


    override fun onBindViewHolder(
        holder: GoodsRecyclerViewAdapter.ViewHolder,
        position: Int
    ) {
        val context = holder.itemView.context
        val goods = goodsList[position]
        val assetPath = "file:///android_asset/${goods.imageName}"
        val avatarPath = "file:///android_asset/${goods.avatarName}"

        holder.binding.userName.text = goods.userName
        holder.binding.price.text = "￥${goods.price}"
        holder.binding.goodsName.text = goods.name
        holder.binding.peopleWant.text = "${goods.peopleWant}人想要"
        if(goods.dianzanCnt != -1) {
            holder.binding.dianzanCnt.text = goods.dianzanCnt.toString()
        }
        if(goods.credict == false) {
            holder.binding.credit.visibility = View.GONE
        }
        if(goods.type != "square") {
            holder.binding.dianzan.visibility = View.GONE
            holder.binding.dianzanCnt.visibility = View.GONE
        }
        if(goods.type == "square") {
            holder.binding.peopleWant.visibility = View.GONE
            holder.binding.price.setTextColor(Color.parseColor("#FF000000"))
        }
        if(goods.baoyou == false) {
            holder.binding.baoyou.visibility = View.GONE
        }
        if(goods.addition == "") {
            holder.binding.additionInfo.visibility = View.GONE
        } else {
            holder.binding.additionInfoText.text = goods.addition
        }

        holder.binding.root.setOnClickListener {
            val intent = Intent(context, GoodsActivity::class.java)
            context.startActivity(intent)
        }

        Glide.with(context)
            .load(Uri.parse(assetPath))
            .placeholder(com.example.mybusyfish.R.drawable.jiazaizhong)
            .error(com.example.mybusyfish.R.drawable.jiazaishibai)
            .override(dpToPx(context, 170f),
                dpToPx(context, 185f)) // 按实际 ImageView 尺寸压缩
            .centerCrop()
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .thumbnail(0.25f) // 先加载低清图
            .into(holder.binding.icGoods)

        // 2️⃣ 加载圆形头像
        Glide.with(context)
            .load(avatarPath)
            .override(dpToPx(context, 13f), dpToPx(context, 13f))
            .circleCrop()
            .error(com.example.mybusyfish.R.drawable.jiazaishibai)
            .thumbnail(0.25f) // 先加载低清图
            .placeholder(com.example.mybusyfish.R.drawable.morentouxiang)
            .into(holder.binding.avatar)

    }

    override fun getItemCount(): Int {
        return goodsList.size
    }

    fun dpToPx(context: Context, dp: Float): Int {
        return (dp * context.resources.displayMetrics.density).toInt()
    }

}