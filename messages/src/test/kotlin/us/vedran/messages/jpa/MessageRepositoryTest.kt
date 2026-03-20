package us.vedran.messages.jpa

import org.bson.types.ObjectId
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals
import kotlin.time.ExperimentalTime

@SpringBootTest
class MessageRepositoryTest @Autowired constructor(private val messageRepository: MessageRepository) {

    @Test
    fun findByUser() {
        val userId = "user-1"
        val message1 = message(userId, "this is my first post!")
        val message2 = message(userId, "this is my first post!")

        val saved = messageRepository.saveAll(listOf(message1, message2))
        val found = messageRepository.findByUserId(userId)
        assertNotNull(found)
        assertEquals(found.size, 2)
        assertEquals(saved.first().content, found.first().content)
    }

    @Test
    fun findByUserIdAndMessageId() {
        val userId = "user-1"
        val message1 = message(userId, "this is my first post!")
        val message2 = message(userId, "here's another post.")
        val message3 = message(userId, "annnd another!", ObjectId().toHexString())
        val message4 = message("another-user", "yay, this is my post!")

        messageRepository.saveAll(listOf(message1, message2, message3, message4));

        val found = messageRepository.findByIdAndUserId(message3.id, userId)
        assertNotNull(found)
        assertEquals(message3.content, found.content)
    }

    @OptIn(ExperimentalTime::class)
    private fun message(userId: String, content: String, messageId: String? = null): Message {
        if (messageId != null) {
            return Message(messageId, userId, content)
        }
        return Message(userId = userId, content = content)
    }
}
