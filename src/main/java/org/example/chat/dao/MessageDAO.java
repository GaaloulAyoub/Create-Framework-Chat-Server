package org.example.chat.dao;


import com.example.chat.dto.MessageDto;

import java.util.concurrent.ConcurrentHashMap;

package tn.rnu.eniso.messagingapp.dal;

import tn.rnu.eniso.messagingapp.model.MessageDTO;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.springframework.stereotype.Repository;


 //DAO (Data Access Object) pour la gestion des messages

@Repository
public class MessageDao{

    private final Map<String, LinkedBlockingQueue<MessageDTO>> queues = new Map<>();

    public boolean addMessage (MessageDTO message) throws InterruptedException {
        return queues.computeIfAbsent(message.getReceiverUserName(), q-> new LinkedBlockingQueue<>()).offer(message);
    };

    public MessageDTO removeMessage (String receiverName) throws InterruptedException {
        return queues.computeIfAbsent(receiverName, q-> new LinkedBlockingQueue<>()).poll(1, TimeUnit.HOURS);
    };
}