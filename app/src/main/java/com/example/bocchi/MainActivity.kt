package com.example.bocchi

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.bocchi.databinding.ActivityMainBinding
import com.example.bocchi.ui.geoquiz.GeoQuizActivity

class MainActivity : ComponentActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGeoQuiz.setOnClickListener {
            val intent = Intent(this, GeoQuizActivity::class.java)
            startActivity(intent)
        }
    }
}
