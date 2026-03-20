package us.vedran.messages.services

import org.springframework.stereotype.Service
import us.vedran.messages.jpa.Message
import us.vedran.messages.jpa.MessageRepository

@Service
class MessagesService(private val messageRepository: MessageRepository) {

    fun getMessages(userId: String): List<Message> {
        return messageRepository.findByUserId(userId)
    }

    fun getMessage(messageId: String, userId: String): Message {
        return messageRepository.findByIdAndUserId(messageId, userId);
    }

    fun save(message: Message): Message {
        return messageRepository.save(message);
    }
}
