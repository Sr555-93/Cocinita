package com.ajcj.cocinita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.ajcj.cocinita.ui.theme.CocinitaTheme
import com.ajcj.cocinita.ui.theme.PaymentScreen

class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			CocinitaTheme {
				Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
					PaymentScreen(modifier = Modifier.padding(innerPadding))
				}
			}
		}
	}
}
