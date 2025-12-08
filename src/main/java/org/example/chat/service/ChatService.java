package org.example.chat.service;


import org.example.chat.dao.MessageDao;
import org.example.chat.dto.MessageDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service pour la logique métier du chat
 * Gère l'envoi et la réception des messages

@Service
public class ChatService {

    private final MessageDao messageDao;

    // Timeout par défaut pour les opérations bloquantes (en millisecondes)
    private static final long DEFAULT_TIMEOUT = 30000; // 30 secondes

    @Autowired
    public ChatService(MessageDao messageDao) {
        this.messageDao = messageDao;
    }

    /**
     * Envoie un message (non bloquant)
     * @param messageDTO le message à envoyer
     */
    public void sendMessage(MessageDTO messageDTO) {
        if (messageDTO == null || messageDTO.getAuteur() == null ||
                messageDTO.getDestinataire() == null || messageDTO.getMessage() == null) {
            throw new IllegalArgumentException("MessageDTO invalide");
        }

        messageDao.saveMessage(messageDTO);
    }

    /**
     * Reçoit un message pour un destinataire (bloquant indéfiniment)
     * @param destinataire le nom du destinataire
     * @return le premier message reçu
     * @throws InterruptedException si l'attente est interrompue
     */
    public MessageDTO receiveMessage(String destinataire) throws InterruptedException {
        if (destinataire == null || destinataire.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom de destinataire invalide");
        }

        return messageDao.getFirstMessage(destinataire.trim());
    }

    /**
     * Reçoit un message pour un destinataire avec timeout
     * @param destinataire le nom du destinataire
     * @param timeoutMillis le timeout en millisecondes
     * @return le premier message ou null si timeout
     * @throws InterruptedException si l'attente est interrompue
     */
    public MessageDTO receiveMessageWithTimeout(String destinataire, long timeoutMillis)
            throws InterruptedException {
        if (destinataire == null || destinataire.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom de destinataire invalide");
        }

        return messageDao.getFirstMessageWithTimeout(destinataire.trim(), timeoutMillis);
    }

    /**
     * Reçoit un message avec le timeout par défaut
     * @param destinataire le nom du destinataire
     * @return le premier message ou null si timeout
     * @throws InterruptedException si l'attente est interrompue
     */
    public MessageDTO receiveMessageWithDefaultTimeout(String destinataire)
            throws InterruptedException {
        return receiveMessageWithTimeout(destinataire, DEFAULT_TIMEOUT);
    }

    /**
     * Obtient le nombre de messages en attente
     * @param destinataire le nom du destinataire
     * @return le nombre de messages en attente
     */
    public int getPendingMessagesCount(String destinataire) {
        if (destinataire == null || destinataire.trim().isEmpty()) {
            return 0;
        }

        return messageDao.getPendingMessagesCount(destinataire.trim());
    }

    /**
     * Modifie le timeout par défaut
     * @param timeoutMillis nouveau timeout en millisecondes
     */
    public void setDefaultTimeout(long timeoutMillis) {
        if (timeoutMillis <= 0) {
            throw new IllegalArgumentException("Le timeout doit être positif");
        }
    }
}
