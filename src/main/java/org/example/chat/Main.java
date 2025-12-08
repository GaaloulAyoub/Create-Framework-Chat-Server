package org.example.chat;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

@SpringBootApplication
public class ChatServerApplication {

    public static void main(String[] args) {
        System.out.println("=== TP4 ----Hallo there ===");
        SpringApplication.run(ChatServerApplication.class, args);
        System.out.println("Chat Server démarré sur http://localhost:8080");
        System.out.println("Endpoints disponibles:");
        System.out.println("  POST /api/chat/send - Envoyer un message");
        System.out.println("  GET  /api/chat/receive/{destinataire}?timeout={ms} - Recevoir un message");
        System.out.println("  GET  /api/chat/pending/{destinataire} - Messages en attente");
    }
}



/**
 * Application principale Spring Boot pour le serveur de chat
 */
