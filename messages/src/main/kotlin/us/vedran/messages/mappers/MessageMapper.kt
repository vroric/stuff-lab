package us.vedran.messages.mappers

import us.vedran.messages.dto.MessageBody
import us.vedran.messages.jpa.Message
import kotlin.time.ExperimentalTime

object MessageMapper {
    @OptIn(ExperimentalTime::class)
    fun toEntity(message: MessageBody): Message {
        return Message(userId = message.userId, content = message.content)
    }

    @OptIn(ExperimentalTime::class)
    fun toDto(message: Message): MessageBody {
        return MessageBody(message.id, message.userId, message.content, message.createdAt)
    }
}
