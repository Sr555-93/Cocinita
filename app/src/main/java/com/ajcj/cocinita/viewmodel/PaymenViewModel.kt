package com.ajcj.cocinita.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.ajcj.cocinita.interfaces.PaymenProcessor

class PaymenViewModel{
	var message by mutableStateOf("Seleccione el metodo de pago")
		private set
	fun pay(processor: PaymenProcessor, amount: Double){
		processor.processPayment(amount)
		message = "Pago procesado: $$amount"
	}
}