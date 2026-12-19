package com.ajcj.cocinita.adapter

import com.ajcj.cocinita.interfaces.PaymenProcessor
import com.ajcj.cocinita.services.StriperService

class StripeAdapter (private val stripe: StriperService): PaymenProcessor {
	override fun processPayment(amount: Double){
		stripe.charge(amount)
	}
}