package com.hahsoft.simpan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.hahsoft.simpan.core.designsystem.primitive.PrimitiveDemo
import com.hahsoft.simpan.core.designsystem.theme.SimpanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpanTheme {
                PrimitiveDemo(modifier = Modifier.fillMaxSize())
            }
        }
    }
}
