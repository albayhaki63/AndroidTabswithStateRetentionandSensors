package com.example.androidtabswithstateretentionandsensors

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)

        // Attach Adapter
        viewPager.adapter = MyViewPagerAdapter(this)

        // Connect Tabs to ViewPager
        TabLayoutMediator(tabLayout, viewPager) { tab, pos ->
            tab.text = listOf("Home", "Status", "Settings")[pos]
        }.attach()
    }
}