package com.ajcj.cocinita.viewmodel

import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoadingViewModel: ViewModel(){
	var completados by mutableIntStateOf(0)
	private set
	
	fun avanzar (){
		viewModelScope.launch {
			for (i in 1..10){
				if (completados<100){
					delay(1000L)
					completados += 1
				}
			}
		}
	}
}