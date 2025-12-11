package org.example.chat.service;


import org.example.chat.dao.MessageDao;
import org.example.chat.dto.MessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ChatService {

    private final MessageDAO dao;

    public ChatService(MessageDAO dao) {
        this.dao = dao;
    }

    public void sendMessage(MessageDTO message) throws InterruptedException {
        dao.addMessage(message);
    }

    public MessageDTO receiveMessage(String receiverName) throws InterruptedException {
        return dao.removeMessage(receiverName);
    }
}
