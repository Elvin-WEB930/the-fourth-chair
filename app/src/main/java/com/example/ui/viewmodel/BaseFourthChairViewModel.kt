package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.local.FourthChairDatabase
import com.example.data.repository.FourthChairRepository

/**
 * Base ViewModel class providing common database repository access
 * and shared infrastructure for all Fourth Chair experience ViewModels.
 */
abstract class BaseFourthChairViewModel(application: Application) : AndroidViewModel(application) {
    protected val database: FourthChairDatabase = FourthChairDatabase.getDatabase(application)
    val repository: FourthChairRepository = FourthChairRepository(database.fourthChairDao())
}
