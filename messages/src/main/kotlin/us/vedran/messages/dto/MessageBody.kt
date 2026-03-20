package us.vedran.messages.dto

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class MessageBody @OptIn(ExperimentalTime::class) constructor(
    val id: String? = null,
    val userId: String,
    val content: String,
    val createdAt: Instant? = null,
)
