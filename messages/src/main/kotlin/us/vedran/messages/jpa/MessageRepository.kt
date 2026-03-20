package us.vedran.messages.jpa

import org.springframework.data.mongodb.repository.MongoRepository
import us.vedran.messages.jpa.Message

interface MessageRepository : MongoRepository<Message, String> {
    fun findByUserId(userId: String): List<Message>
    fun findByIdAndUserId(messageId: String?, userId: String): Message
}
