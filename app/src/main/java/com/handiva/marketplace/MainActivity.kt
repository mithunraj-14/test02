package com.handiva.marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.handiva.marketplace.data.HandivaViewModel
import com.handiva.marketplace.navigation.HandivaApp
import com.handiva.marketplace.theme.HandivaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as HandivaApplication
        setContent {
            HandivaTheme {
                val viewModel: HandivaViewModel = viewModel(
                    factory = HandivaViewModel.Factory(app.repository)
                )
                HandivaApp(viewModel = viewModel)
            }
        }
    }
}
