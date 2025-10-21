package com.example.mybusyfish

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.mybusyfish.databinding.ActivityIdleBinding

class SellIdleActivity: AppCompatActivity() {
    private lateinit var binding: ActivityIdleBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityIdleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val baseUrl = "file:///android_asset/"
        val maixianzhiUrl = Uri.parse("${baseUrl}sellidle.jpg")
        Glide.with(this)
            .load(maixianzhiUrl)
            .diskCacheStrategy(DiskCacheStrategy.ALL)  // 缓存优化
            .override(binding.sellIdle.width, binding.sellIdle.height)                      // 按需缩放，防止OOM
            .centerCrop()
            .into(binding.sellIdle)
        binding.guanbiIdle.setOnClickListener { finish() }
    }
}