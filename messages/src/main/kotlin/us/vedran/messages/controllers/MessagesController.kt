package us.vedran.messages.controllers

import org.springframework.web.bind.annotation.*
import us.vedran.messages.dto.MessageBody
import us.vedran.messages.mappers.MessageMapper
import us.vedran.messages.services.MessagesService

@RestController
@RequestMapping("/messages")
class MessagesController(private val messagesService: MessagesService) {

    @GetMapping("/{userId}")
    fun getMessages(@PathVariable userId: String): List<MessageBody> {
        return messagesService.getMessages(userId).map { MessageMapper.toDto(it) }
    }

    @GetMapping("/{userId}/{messageId}")
    fun getMessage(@PathVariable userId: String, @PathVariable messageId: String): MessageBody {
        return messagesService.getMessage(messageId, userId).let { MessageMapper.toDto(it) }
    }

    @PostMapping
    fun postMessage(@RequestBody message: MessageBody): MessageBody {
        return messagesService.save(MessageMapper.toEntity(message)).let { MessageMapper.toDto(it) }
    }
}
