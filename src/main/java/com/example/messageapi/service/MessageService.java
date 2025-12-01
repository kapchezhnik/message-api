package com.example.messageapi.service;

import com.example.messageapi.model.Message;
import com.example.messageapi.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    @Autowired
    private MessageRepository messageRepository;

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Optional<Message> getMessageById(Integer id) {
        return messageRepository.findById(id);
    }

    public List<Message> searchMessages(String text) {
        return messageRepository.findByTextContaining(text);
    }

    public Message addMessage(String text) {
        Message message = new Message();
        message.setText(text);
        return messageRepository.save(message);
    }

    public Integer getMessageCount() {
        return (int) messageRepository.count();
    }

    public void deleteMessage(Integer id) {
        messageRepository.deleteById(id);
    }

    public Message updateMessage(Integer id, String text) {
        Optional<Message> message = messageRepository.findById(id);
        if (message.isPresent()) {
            message.get().setText(text);
            return messageRepository.save(message.get());
        }
        return null;
    }
}
