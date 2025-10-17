package com.example.mybusyfish

import android.content.Context
import android.graphics.Typeface
import android.util.AttributeSet
import android.util.Log
import androidx.appcompat.widget.AppCompatTextView

private const val TAG = "CustomFontTextView"

class CustomFontTextView @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null ):
    AppCompatTextView(context, attrs) {
        init {
            if (!isInEditMode) {
                try {
                    val typeface = Typeface.createFromAsset(context.assets, "fonts/dongfangkai.ttf")
                    setTypeface(typeface)
                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d(TAG, "转换字体失败: 转换失败了兄弟")
                    setTypeface(Typeface.DEFAULT)
                }
            }
        }

}