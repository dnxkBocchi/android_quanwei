package com.example.bocchi.ui.criminal

import androidx.lifecycle.ViewModel
import com.example.bocchi.database.criminal.CrimeRepository

class CrimeListViewModel : ViewModel() {
    private val crimeRepository = CrimeRepository.get()
    val crimes = crimeRepository.getCrimes()
}