package com.josenromero.myfirstlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.josenromero.myfirstlist.presentation.home.HomeScreenRoot
import com.josenromero.myfirstlist.ui.theme.MyFirstListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstListTheme {
                HomeScreenRoot()
            }
        }
    }
}
