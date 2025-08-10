package com.operarios360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import com.operarios360.presentation.HomePage
import com.operarios360.ui.theme.Operarios360Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Operarios360Theme {
                Surface(color = MaterialTheme.colors.background) {
                    HomePage()
                }
            }
        }
    }
}