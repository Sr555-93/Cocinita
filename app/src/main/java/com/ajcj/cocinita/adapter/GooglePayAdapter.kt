package com.ajcj.cocinita.adapter

import com.ajcj.cocinita.interfaces.PaymenProcessor
import com.ajcj.cocinita.services.GooglePayService

class GooglePayAdapter (private val googlePay: GooglePayService): PaymenProcessor {
	
	override fun processPayment(amount: Double){
		googlePay.payWithService(amount)
	}
}