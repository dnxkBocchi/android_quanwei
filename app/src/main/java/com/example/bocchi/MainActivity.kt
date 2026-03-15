package com.example.bocchi

import android.content.Intent
import android.os.Bundle
import com.example.bocchi.databinding.ActivityMainBinding
import com.example.bocchi.ui.base.BaseActivity
import com.example.bocchi.ui.criminal.CrimeActivity
import com.example.bocchi.ui.geoquiz.GeoQuizActivity

private const val TAG = "MainActivity"

class MainActivity : BaseActivity() {
    // lateinit: 变量稍后初始化
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setCenterTitle(TAG)

        binding.btnGeoQuiz.setOnClickListener {
            val intent = Intent(this, GeoQuizActivity::class.java)
            startActivity(intent)
        }

        binding.btnCrime.setOnClickListener {
            val intent = Intent(this, CrimeActivity::class.java)
            startActivity(intent)
        }
    }
}
