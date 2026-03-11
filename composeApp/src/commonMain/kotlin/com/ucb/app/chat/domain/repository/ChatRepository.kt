package com.ucb.app.chat.domain.repository

import com.ucb.app.chat.domain.model.ChatMessageModel

interface ChatRepository {
    suspend fun chatRepository(model: ChatMessageModel)
}