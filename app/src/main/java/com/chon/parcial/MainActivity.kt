package com.chon.parcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.chon.parcial.data.ServiceLocator
import com.chon.parcial.ui.navegation.AppNavHost
import com.chon.parcial.ui.theme.ParcialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = ServiceLocator.provideRepo(applicationContext)

        setContent {
            ParcialTheme {
                AppNavHost(repo = repo)
            }
        }
    }
}
