package com.example.mybusyfish

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        preloadLargeImages()
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 1500)
    }

    private fun preloadLargeImages() {

        val baseUrl = "file:///android_asset/"
        val eyushanUrl = Uri.parse("${baseUrl}eyushan.jpg")
        val sunwukongUrl = Uri.parse("${baseUrl}sunwukong.jpg")
        val xiaomabaoliUrl = Uri.parse("${baseUrl}xiaomabaoli.jpg")
        val ershisishiUrl = Uri.parse("${baseUrl}ershisishi.jpg")


        val nailongiUrl = Uri.parse("${baseUrl}nailong.jpg")
        val jisuanUrl = Uri.parse("${baseUrl}jisuan.jpg")
        val padUrl = Uri.parse("${baseUrl}pad.jpg")
        val shouhuanUrl = Uri.parse("${baseUrl}shouhuan.jpg")
        val xiaoshuoUrl = Uri.parse("${baseUrl}xiaoshuo.jpg")
        val xuzhaoruUrl = Uri.parse("${baseUrl}xuzhaoru.jpg")



        val urls = listOf(
            eyushanUrl,
            ershisishiUrl,
            nailongiUrl,
            jisuanUrl,
            padUrl,
            shouhuanUrl,
            xiaoshuoUrl,
            xuzhaoruUrl
        )

        urls.forEach { url ->
            Glide.with(applicationContext)
                .asBitmap()
                .load(url)
                .skipMemoryCache(false)
                .preload()
        }

        Glide.with(applicationContext)
            .asBitmap()
            .load(xiaomabaoliUrl)
            .apply(RequestOptions.bitmapTransform(RoundedCorners(15)))
            .skipMemoryCache(false)
            .preload()

        Glide.with(applicationContext)
            .asBitmap()
            .load(sunwukongUrl)
            .apply(RequestOptions.bitmapTransform(RoundedCorners(15)))
            .skipMemoryCache(false)
            .preload()
    }
}