package com.example.bocchi.ui.base

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.bocchi.databinding.ActivityBaseBinding

private const val TAG = "BaseActivity"

abstract class BaseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBaseBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBaseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 配置 Toolbar
        setSupportActionBar(binding.tbBaseToolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false) // 禁用默认左侧标题

        // 默认开启返回键（如果不是主页的话）
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.tbBaseToolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    /**
     * 设置居中标题文字
     */
    fun setCenterTitle(title: String) {
        Log.d(TAG, "setCenterTitle: $title")
        binding.tvBaseTitle.text = title
    }

    /**
     * 如果某个页面不需要返回按钮（比如主页），可以调用这个
     */
    fun hideBackButton() {
        supportActionBar?.setDisplayHomeAsUpEnabled(false)
    }
}