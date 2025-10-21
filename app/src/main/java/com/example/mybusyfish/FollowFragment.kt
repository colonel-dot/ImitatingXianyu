package com.example.mybusyfish

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.transition.Visibility
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentFollowBinding

class FollowFragment : Fragment() {
    private lateinit var binding: FragmentFollowBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFollowBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initBaseView()
        binding.zhideguanzhuLayout.guanzhuLayout.setOnClickListener { toFollow() }
    }

    fun toFollow() {
        Toast.makeText(context, "关注成功", Toast.LENGTH_SHORT).show()
        binding.zhideguanzhuLayout.guanzhuLayout.visibility = View.GONE
    }

    fun initBaseView() {
        val baseUrl = "file:///android_asset/"
        val shangyiUrl = Uri.parse("${baseUrl}lianmaoshangyi.jpg")
        val qiuxieUrl = Uri.parse("${baseUrl}qiuxie.jpg")
        val dianjurenUrl = Uri.parse("${baseUrl}dianjuren.jpg")


        Glide.with(this)
            .load(shangyiUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.woguanzhude.goodsImage.width, binding.woguanzhude.goodsImage.width)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.woguanzhude.goodsImage)
        Glide.with(this)
            .load(qiuxieUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.woguanzhude.goodsImage.width, binding.woguanzhude.goodsImage.width)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.woguanzhude.goodsImage2)

        Glide.with(this)
            .load(qiuxieUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.woguanzhude.goodsImage.width, binding.woguanzhude.goodsImage.width)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.woguanzhude.goodsImage2)

        Glide.with(this)
            .load(dianjurenUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.zhideguanzhuLayout.goodsImage.width, binding.zhideguanzhuLayout.goodsImage.width)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.zhideguanzhuLayout.goodsImage)
    }
}