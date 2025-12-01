package com.example.messageapi.controller;

import com.example.messageapi.model.Message;
import com.example.messageapi.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages() {
        return ResponseEntity.ok(messageService.getAllMessages());
    }

    @GetMapping("/{index}")
    public ResponseEntity<Message> getMessageById(@PathVariable Integer index) {
        Optional<Message> message = messageService.getMessageById(index);
        return message.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search/{text}")
    public ResponseEntity<List<Message>> searchMessages(@PathVariable String text) {
        return ResponseEntity.ok(messageService.searchMessages(text));
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> getMessageCount() {
        return ResponseEntity.ok(messageService.getMessageCount());
    }

    @PostMapping("/{index}/create")
    public ResponseEntity<Message> addMessage(
            @PathVariable Integer index,
            @RequestBody String text) {
        Message message = messageService.addMessage(text);
        return ResponseEntity.accepted().body(message);
    }

    @DeleteMapping("/search/{text}")
    public ResponseEntity<Void> deleteMessagesByText(@PathVariable String text) {
        List<Message> messages = messageService.searchMessages(text);
        messages.forEach(msg -> messageService.deleteMessage(msg.getId()));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{index}")
    public ResponseEntity<Message> updateMessage(
            @PathVariable Integer index,
            @RequestBody String message) {
        Message updated = messageService.updateMessage(index, message);
        return updated != null ? ResponseEntity.accepted().body(updated)
                : ResponseEntity.notFound().build();
    }
}
