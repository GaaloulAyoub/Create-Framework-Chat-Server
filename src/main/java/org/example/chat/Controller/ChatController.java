package org.example.chat.Controller;



import org.example.chat.dto.MessageDTO;
import org.example.chat.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.HashMap;
import java.util.Map;

/**
 * Controller REST pour les opérations de chat
 * Gère les endpoints /send et /receive
 */
@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*") // Autorise les requêtes cross-origin pour les tests
public class ChatController {

    private final ChatService chatService;

    @Autowired
    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    /**
     * Endpoint pour envoyer un message (non bloquant)
     * POST /api/chat/send
     * @param messageDTO le message à envoyer
     * @return confirmation de l'envoi
     */
    @PostMapping("/send")
    public ResponseEntity<Map<String, Object>> sendMessage(@RequestBody MessageDTO messageDTO) {
        try {
            chatService.sendMessage(messageDTO);

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Message envoyé avec succès");
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", e.getMessage());
            errorResponse.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", "Erreur interne du serveur");
            errorResponse.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Endpoint pour recevoir un message (bloquant avec timeout configurable)
     * GET /api/chat/receive/{destinataire}?timeout={timeoutMillis}
     * @param destinataire le nom du destinataire
     * @param timeout le timeout en millisecondes (optionnel, défaut: 30000)
     * @return le premier message reçu ou null si timeout
     */
    @GetMapping("/receive/{destinataire}")
    public ResponseEntity<Object> receiveMessage(
            @PathVariable String destinataire,
            @RequestParam(defaultValue = "30000") long timeout) {
        try {
            MessageDTO message = chatService.receiveMessageWithTimeout(destinataire, timeout);

            if (message == null) {
                Map<String, Object> timeoutResponse = new HashMap<>();
                timeoutResponse.put("status", "timeout");
                timeoutResponse.put("message", "Aucun message reçu dans le délai imparti");
                timeoutResponse.put("destinataire", destinataire);
                timeoutResponse.put("timeout", timeout);
                timeoutResponse.put("timestamp", System.currentTimeMillis());

                return ResponseEntity.ok(timeoutResponse);
            }

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", message);
            response.put("timeout", timeout);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", e.getMessage());
            errorResponse.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", "Erreur interne du serveur");
            errorResponse.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Endpoint pour obtenir le nombre de messages en attente
     * GET /api/chat/pending/{destinataire}
     * @param destinataire le nom du destinataire
     * @return le nombre de messages en attente
     */
    @GetMapping("/pending/{destinataire}")
    public ResponseEntity<Map<String, Object>> getPendingMessages(@PathVariable String destinataire) {
        try {
            int count = chatService.getPendingMessagesCount(destinataire);

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("destinataire", destinataire);
            response.put("pendingMessages", count);
            response.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", "Erreur interne du serveur");
            errorResponse.put("timestamp", System.currentTimeMillis());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}