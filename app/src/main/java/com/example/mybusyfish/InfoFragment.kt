package com.example.mybusyfish

import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.PopupWindow
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.FragmentInfoBinding
import com.example.mybusyfish.model.Goods
import jp.wasabeef.recyclerview.animators.ScaleInAnimator

class InfoFragment  : Fragment() {
    private lateinit var binding: FragmentInfoBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val baseUrl = "file:///android_asset/"
        val maixianzhiUrl = Uri.parse("${baseUrl}mutongshouzuo.jpg")
        val closerUrl = Uri.parse("${baseUrl}closer.jpg")
        Glide.with(this)
            .load(maixianzhiUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.infoList1Layout.xingqu1Avatar.width, binding.infoList1Layout.xingqu1Avatar.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.infoList1Layout.xingqu1Avatar)

        Glide.with(this)
            .load(closerUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.infoList1Layout.xingqu1Avatar.width, binding.infoList1Layout.xingqu1Avatar.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.infoList1Layout.xingqu2Avatar)
        binding.infoList1Layout.guanzhuLayout.setOnClickListener {
            binding.infoList1Layout.guanzhuText.setTextColor(Color.parseColor("#808080"))
            binding.infoList1Layout.guanzhuText.text = "已关注"
        }
        binding.infoList1Layout.guanzhuLayout2.setOnClickListener {
            binding.infoList1Layout.guanzhuText2.setTextColor(Color.parseColor("#808080"))
            binding.infoList1Layout.guanzhuText2.text = "已关注"
        }
    }
}
