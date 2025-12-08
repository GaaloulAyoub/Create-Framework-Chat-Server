package org.example.chat.dao;


import com.example.chat.dto.MessageDTO;
import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * DAO (Data Access Object) pour la gestion des messages
 * Utilise des LinkedBlockingQueue pour stocker les messages par destinataire
 */
@Repository
public class MessageDao {

    // Map pour stocker les queues de messages par destinataire
    private final ConcurrentHashMap<String, LinkedBlockingQueue<MessageDTO>> messageQueues;

    public MessageDao() {
        this.messageQueues = new ConcurrentHashMap<>();
    }

    /**
     * Ajoute un message à la queue du destinataire
     * @param messageDTO le message à stocker
     */
    public void saveMessage(MessageDTO messageDTO) {
        messageQueues.computeIfAbsent(messageDTO.getDestinataire(),
                        k -> new LinkedBlockingQueue<>())
                .offer(messageDTO);
    }

    /**
     * Récupère le premier message pour un destinataire (bloquant)
     * @param destinataire le nom du destinataire
     * @return le premier message de la queue
     * @throws InterruptedException si l'attente est interrompue
     */
    public MessageDTO getFirstMessage(String destinataire) throws InterruptedException {
        LinkedBlockingQueue<MessageDTO> queue = messageQueues.computeIfAbsent(destinataire,
                k -> new LinkedBlockingQueue<>());

        // take() bloque indéfiniment jusqu'à ce qu'un message soit disponible
        return queue.take();
    }

    /**
     * Récupère le premier message pour un destinataire avec un timeout
     * @param destinataire le nom du destinataire
     * @param timeoutMillis le timeout en millisecondes
     * @return le premier message ou null si timeout
     * @throws InterruptedException si l'attente est interrompue
     */
    public MessageDTO getFirstMessageWithTimeout(String destinataire, long timeoutMillis)
            throws InterruptedException {
        LinkedBlockingQueue<MessageDTO> queue = messageQueues.computeIfAbsent(destinataire,
                k -> new LinkedBlockingQueue<>());

        // poll() avec timeout
        return queue.poll(timeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    /**
     * Obtient le nombre de messages en attente pour un destinataire
     * @param destinataire le nom du destinataire
     * @return le nombre de messages en attente
     */
    public int getPendingMessagesCount(String destinataire) {
        LinkedBlockingQueue<MessageDTO> queue = messageQueues.get(destinataire);
        return queue != null ? queue.size() : 0;
    }
}