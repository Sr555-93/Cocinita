package com.ajcj.cocinita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ajcj.cocinita.components.LoadingScreen
import com.ajcj.cocinita.ui.theme.CocinitaTheme
import com.ajcj.cocinita.screens.PaymentScreen


class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			CocinitaTheme {
				Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
					//PaymentScreen(modifier = Modifier.padding(innerPadding))
					Box(
						modifier = Modifier
							.fillMaxSize()
							.padding(innerPadding),
							contentAlignment = Alignment.Center
					) {
						LoadingScreen()
					}
				}
			}
		}
	}
}
