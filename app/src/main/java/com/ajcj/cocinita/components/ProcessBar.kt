package com.ajcj.cocinita.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProcessBar(progress: Float){
	LinearProgressIndicator(
		progress ={ progress },
		modifier = Modifier.fillMaxWidth()
	)
}
@Composable
fun CircularProcessBar(progress: Float){
	CircularProgressIndicator (
	progress = { progress },
	modifier = Modifier.size(48.dp)
	)
}