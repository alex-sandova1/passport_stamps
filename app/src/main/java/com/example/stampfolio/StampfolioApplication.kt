package com.example.stampfolio

import android.app.Application
import com.example.stampfolio.data.local.AppDatabase
import com.example.stampfolio.data.repository.UserRepositoryImpl
import com.example.stampfolio.domain.repository.UserRepository
import com.example.stampfolio.ui.auth.AuthViewModel

class StampfolioApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val userRepository: UserRepository by lazy { UserRepositoryImpl(database.userDao()) }
    val authViewModelFactory by lazy { AuthViewModel.provideFactory(userRepository) }
}
