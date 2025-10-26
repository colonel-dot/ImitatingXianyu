package com.example.mybusyfish

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.mybusyfish.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val TAG = "MainActivity"

    // ✅ 缓存 Fragment 变量
    private var homeFragment: HomeFragment? = null
    private var locationFragment: LocationFragment? = null
    private var infoFragment: InfoFragment? = null
    private var mineFragment: MineFragment? = null
    private var currentFragment: Fragment? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 适配沉浸式状态栏
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sysBars.left, sysBars.top, sysBars.right, sysBars.bottom)
            insets
        }
        binding.activity = this

        initBottomClick()

        // ✅ 只创建一次 HomeFragment
        homeFragment = HomeFragment()
        switchFragment(homeFragment!!)
        setHomeIcon()
    }

    /** ✅ Fragment 缓存切换方法 */
    private fun switchFragment(target: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()

        if (currentFragment == null) {
            transaction.add(R.id.main_fragment, target).commit()
            currentFragment = target
            return
        }

        if (target.isAdded) {
            transaction.hide(currentFragment!!).show(target).commit()
        } else {
            transaction.hide(currentFragment!!).add(R.id.main_fragment, target).commit()
        }

        currentFragment = target
    }

    private fun initBottomClick() {
        binding.bottomNavigation.homeIcon.setOnClickListener { toHomeFragment() }
        binding.bottomNavigation.locationIcon.setOnClickListener { toLocationFragment() }
        binding.bottomNavigation.infoIcon.setOnClickListener { toInfoFragment() }
        binding.bottomNavigation.mineIcon.setOnClickListener { toMineFragment() }
        binding.bottomNavigation.sellIdleBg.setOnClickListener { toSellActivity() }
    }

    /** ✅ 以下都不会重复创建 Fragment */
    fun toHomeFragment() {
        if (homeFragment == null) homeFragment = HomeFragment()
        switchFragment(homeFragment!!)
        setHomeIcon()
    }

    fun toLocationFragment() {
        Log.d(TAG, "切换位置Fragment")
        if (locationFragment == null) locationFragment = LocationFragment()
        switchFragment(locationFragment!!)
        setLocationIcon()
    }

    fun toInfoFragment() {
        if (infoFragment == null) infoFragment = InfoFragment()
        switchFragment(infoFragment!!)
        setInfoIcon()
    }

    fun toMineFragment() {
        if (mineFragment == null) mineFragment = MineFragment()
        switchFragment(mineFragment!!)
        setMineIcon()
    }

    fun toSellActivity() {
        startActivity(Intent(this, SellIdleActivity::class.java))
    }

    /** ✅ 图标状态切换 */
    private fun setHomeIcon() {
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_selected)
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.location)
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.chat_dot)
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine)
    }

    private fun setLocationIcon() {
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.dingwei_selected)
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_normal)
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.chat_dot)
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine)
    }

    private fun setInfoIcon() {
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.info_selected)
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_normal)
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.location)
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine)
    }

    private fun setMineIcon() {
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine_selected)
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.chat_dot)
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_normal)
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.location)
    }
}
