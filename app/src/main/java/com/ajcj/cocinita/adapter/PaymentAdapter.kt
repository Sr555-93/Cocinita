package com.ajcj.cocinita.adapter

import com.ajcj.cocinita.interfaces.PaymenProcessor
import com.ajcj.cocinita.services.PaypalServices

class PaymentAdapter (private val paypal: PaypalServices): PaymenProcessor{
	override fun processPayment(amount:Double){
		paypal.makePayment(amount)
	}

}