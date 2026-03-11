package com.ucb.app.card.domain.repository

import com.ucb.app.card.domain.model.CardPaymentModel

interface PaymentRepository {
    suspend fun payWithCard(model: CardPaymentModel)
}