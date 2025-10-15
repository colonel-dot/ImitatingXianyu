package com.example.mybusyfish

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

class WrapContentViewPager2Layout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private var viewPager2: ViewPager2? = null

    override fun onFinishInflate() {
        super.onFinishInflate()
        // 自动找到内部的 ViewPager2
        viewPager2 = findViewPager2(this)
        setupHeightListener()
    }

    private fun findViewPager2(view: View): ViewPager2? {
        if (view is ViewPager2) return view
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                val found = findViewPager2(view.getChildAt(i))
                if (found != null) return found
            }
        }
        return null
    }

    private fun setupHeightListener() {
        viewPager2?.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                post { updateHeight(position) }
            }
        })
    }

    private fun updateHeight(position: Int) {
        val recyclerView = viewPager2?.getChildAt(0) as? RecyclerView ?: return
        val viewHolder = recyclerView.findViewHolderForAdapterPosition(position)?.itemView ?: return

        viewHolder.measure(
            MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY),
            MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
        )
        val newHeight = viewHolder.measuredHeight
        val layoutParams = viewPager2?.layoutParams
        layoutParams?.height = newHeight
        viewPager2?.layoutParams = layoutParams
    }
}
