package com.example.mybusyfish

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ViewConfiguration
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs
import kotlin.math.max

/**
 * RecyclerView that more strictly prevents parent (e.g. horizontal ViewPager2) from intercepting
 * touch events. Only when a clear horizontal gesture is detected (dx > touchSlop AND dx > dy * factor)
 * will it allow the parent to intercept.
 *
 * Usage:
 *  - In code, call setParentViewPager(parentViewPager) if parent isn't discoverable automatically.
 *  - Or use it directly in XML replacing RecyclerView class with full package name.
 */
class DirectionalLockRecyclerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : RecyclerView(context, attrs, defStyle) {

    // factor to multiply vertical movement. Higher -> require much more horizontal movement.
    private val HORIZONTAL_FACTOR = 2.5f

    private val touchSlop = ViewConfiguration.get(context).scaledTouchSlop
    private var startX = 0f
    private var startY = 0f
    private var activePointerId = MotionEvent.INVALID_POINTER_ID
    private var parentViewPager: ViewPager2? = null

    fun setParentViewPager(pager: ViewPager2?) {
        parentViewPager = pager
    }

    // attempt to auto find parent ViewPager2 when attached to window
    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        // try to find nearest ancestor ViewPager2 if not explicitly set
        if (parentViewPager == null) {
            var p = parent
            while (p != null && p !is ViewPager2) {
                p = if (p is android.view.View) p.parent else null
            }
            if (p is ViewPager2) parentViewPager = p
        }
    }

    override fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        try {
            when (e.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    activePointerId = e.getPointerId(0)
                    startX = e.x
                    startY = e.y
                    // initially tell parent not to intercept; we'll allow it later if it's horizontal
                    parentViewPager?.requestDisallowInterceptTouchEvent(true)
                }
                MotionEvent.ACTION_POINTER_DOWN -> {
                    val index = e.actionIndex
                    activePointerId = e.getPointerId(index)
                    startX = e.getX(index)
                    startY = e.getY(index)
                }
                MotionEvent.ACTION_MOVE -> {
                    val pid = activePointerId
                    val index = e.findPointerIndex(pid)
                    if (index < 0) breakInterceptCheck()
                    val x = e.getX(index)
                    val y = e.getY(index)
                    val dx = x - startX
                    val dy = y - startY

                    val absDx = abs(dx)
                    val absDy = abs(dy)

                    // Strict condition to allow parent intercept:
                    // 1) horizontal movement exceeds touchSlop
                    // 2) horizontal movement significantly larger than vertical (factor)
                    if (absDx > touchSlop && absDx > absDy * HORIZONTAL_FACTOR) {
                        // allow parent to intercept (user is doing a clear horizontal swipe)
                        parentViewPager?.requestDisallowInterceptTouchEvent(false)
                        // return false so parent can handle (don't intercept here)
                        return false
                    } else {
                        // keep the touch for this RecyclerView (vertical or ambiguous)
                        parentViewPager?.requestDisallowInterceptTouchEvent(true)
                        // do not intercept here either (let child handle via onTouchEvent)
                        return false
                    }
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    activePointerId = MotionEvent.INVALID_POINTER_ID
                    parentViewPager?.requestDisallowInterceptTouchEvent(false)
                }
            }
        } catch (t: Throwable) {
            // fallback: don't crash on bad pointer index
            activePointerId = MotionEvent.INVALID_POINTER_ID
        }
        return super.onInterceptTouchEvent(e)
    }

    private fun breakInterceptCheck() {
        activePointerId = MotionEvent.INVALID_POINTER_ID
        parentViewPager?.requestDisallowInterceptTouchEvent(true)
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        // keep normal behavior, but ensure parent disallow while vertical scrolling in progress
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                parentViewPager?.requestDisallowInterceptTouchEvent(true)
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                parentViewPager?.requestDisallowInterceptTouchEvent(false)
            }
        }
        return super.onTouchEvent(e)
    }
}
