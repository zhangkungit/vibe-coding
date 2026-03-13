package com.vibecoding.portfolio.controller;

import com.vibecoding.portfolio.dto.MessageRequest;
import com.vibecoding.portfolio.entity.Message;
import com.vibecoding.portfolio.repository.MessageRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageRepository messageRepository;

    public MessageController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @GetMapping
    public List<Message> getMessages() {
        return messageRepository.findAllByOrderByCreateTimeDesc();
    }

    @PostMapping
    public Message createMessage(@Valid @RequestBody MessageRequest request) {
        Message message = new Message();
        message.setName(request.name().trim());
        message.setContent(request.content().trim());
        return messageRepository.save(message);
    }
}
