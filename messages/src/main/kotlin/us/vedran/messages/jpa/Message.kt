package us.vedran.messages.jpa

import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Document(collection = "messages")
data class Message @OptIn(ExperimentalTime::class) constructor(
    @Id
    val id: String = ObjectId().toHexString(),
    @Indexed
    val userId: String,
    val content: String,
    val createdAt: Instant = Clock.System.now(),
)
