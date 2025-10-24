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
    private val TAG = "MainActivity"
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.activity = this
        val functionFragmentList : List<Fragment> = arrayListOf(HomeFragment())
        replaceFragment(HomeFragment())
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_selected)

    }

    fun replaceFragment(fragment: Fragment){
        val fragmenManager = supportFragmentManager
        val transaction = fragmenManager.beginTransaction()
        transaction.replace(R.id.main_fragment, fragment)
        transaction.commit()
    }

    fun toHomeFragment() {
        replaceFragment(HomeFragment())
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_selected)
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.location)
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine)
    }

    fun toLocationFragment(){
        Log.d(TAG, "马上要替换位置碎片了")
        replaceFragment(LocationFragment())
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.dingwei_selected)
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_normal)
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.chat_dot)
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine)
    }

    fun toInfoFragment(){
        replaceFragment(InfoFragment())
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.info_selected)
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_normal)
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.location)
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine)
    }

    fun toSellActivity(){
        val intent = Intent(this, SellIdleActivity::class.java)
        startActivity(intent)
    }

    fun toMineFragment(){
        replaceFragment(MineFragment())
        binding.bottomNavigation.mineIcon.setImageResource(R.drawable.mine_selected)
        binding.bottomNavigation.infoIcon.setImageResource(R.drawable.chat_dot)
        binding.bottomNavigation.homeIcon.setImageResource(R.drawable.home_normal)
        binding.bottomNavigation.locationIcon.setImageResource(R.drawable.location)
    }

}