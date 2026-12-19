package com.ajcj.cocinita.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import com.ajcj.cocinita.adapter.GooglePayAdapter
import com.ajcj.cocinita.adapter.PaymentAdapter
import com.ajcj.cocinita.adapter.StripeAdapter
import com.ajcj.cocinita.services.GooglePayService
import com.ajcj.cocinita.services.PaypalServices
import com.ajcj.cocinita.services.StriperService
import com.ajcj.cocinita.viewmodel.PaymenViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun PaymentScreen(modifier: Modifier) {
	
	val viewModel = remember {
		PaymenViewModel()
	}
	
	val paypal = remember { PaypalServices() }
	val stripe = remember { StriperService() }
	val googlePay = remember { GooglePayService() }
	
	Column (modifier  = Modifier
		.fillMaxSize()          // Ocupa toda la pantalla disponible
		.padding(16.dp),         // Margen general para que no pegue a los bordes
		horizontalAlignment = Alignment.CenterHorizontally, // Centra el botón horizontalmente
		verticalArrangement = Arrangement.Center) {
		
		Text(text = viewModel.message)
		
		Button(
			onClick = {
				viewModel.pay(
					PaymentAdapter(paypal),
					25.50
				)
			}
		) {
			Text("Pagar con PayPal")
		}
		
		Button(
			onClick = {
				viewModel.pay(
					StripeAdapter(stripe),
					30.00
				)
			}
		) {
			Text("Pagar con Stripe")
		}
		
		Button(
			onClick = {
				viewModel.pay(
					GooglePayAdapter(googlePay),
					40.00
				)
			}
		) {
			Text("Pagar con Google Pay")
		}
	}
}