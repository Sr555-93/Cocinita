package com.ajcj.cocinita.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ajcj.cocinita.viewmodel.LoadingViewModel
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun LoadingScreen(
	viewModel: LoadingViewModel = viewModel()
){
	val progreso = viewModel.completados / 100f
	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente cada elemento
		verticalArrangement = Arrangement.spacedBy(16.dp)
	){
		CircularProcessBar(progress = progreso)
		Text("Carga: ${viewModel.completados}%")
		Button(onClick = {
			viewModel.avanzar()
		}) {
			Text ("Avanzar")
		}
	}
}