package com.example.bocchi.ui.criminal

import android.os.Bundle
import com.example.bocchi.R
import com.example.bocchi.databinding.ActivityCrimeBinding
import com.example.bocchi.ui.base.BaseActivity

class CrimeActivity : BaseActivity() {
    private lateinit var binding: ActivityCrimeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCrimeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setCenterTitle("Crime")

        val currentFragment = supportFragmentManager.findFragmentById(R.id.fl_fragment_container)
        if (currentFragment == null) {
            val fragment = CrimeListFragment()
            supportFragmentManager
                .beginTransaction()
                .add(R.id.fl_fragment_container, fragment)
                .commit()
        }
    }
}