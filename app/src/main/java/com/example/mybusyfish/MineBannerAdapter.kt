package com.example.mybusyfish

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mybusyfish.databinding.FragmentLocationBinding
import com.example.mybusyfish.databinding.MineLunboBinding
import com.example.mybusyfish.model.MyBanner
import kotlin.contracts.contract

class MineBannerAdapter(private val list: List<MyBanner>) : RecyclerView.Adapter<MineBannerAdapter.ViewHolder>() {
    //private val list : List<MyBanner> = mutableListOf()
    class ViewHolder(val binding: MineLunboBinding) : RecyclerView.ViewHolder(binding.root) {

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MineBannerAdapter.ViewHolder {
        val binding = MineLunboBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MineBannerAdapter.ViewHolder, position1: Int) {
        var position = position1 % list.size
        holder.binding.tips.text = list[position].name
        holder.binding.mineContent.text = list[position].text
        holder.binding.icTips.setImageResource(list[position].path)
    }

    override fun getItemCount(): Int {
        return Int.MAX_VALUE
    }
}