package com.example.stampfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stampfolio.data.local.AppDatabase
import com.example.stampfolio.data.repository.UserRepositoryImpl
import com.example.stampfolio.ui.auth.AuthNavigation
import com.example.stampfolio.ui.auth.AuthViewModel
import com.example.stampfolio.ui.theme.StampfolioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val userRepository = UserRepositoryImpl(database.userDao())

        setContent {
            StampfolioTheme {
                val authViewModel: AuthViewModel = viewModel(
                    factory = AuthViewModel.provideFactory(userRepository)
                )
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = MaterialTheme.colorScheme.background,
                        contentWindowInsets = WindowInsets(0)
                    ) { innerPadding ->
                        AuthNavigation(
                            viewModel = authViewModel,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
