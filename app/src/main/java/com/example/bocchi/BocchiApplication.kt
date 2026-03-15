package com.example.bocchi

import android.app.Application
import com.example.bocchi.database.criminal.CrimeRepository

// 在应用启动后就初始化CrimeRepository
class BocchiApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        CrimeRepository.initialize(this)
    }
}