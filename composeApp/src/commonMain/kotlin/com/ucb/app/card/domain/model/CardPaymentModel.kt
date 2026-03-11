package com.ucb.app.card.domain.model

data class CardPaymentModel(
    val exp: String,
    val cvv: String,
    val cardNumber: String,
    val holder : String,
    val amount: Double
) {

}
