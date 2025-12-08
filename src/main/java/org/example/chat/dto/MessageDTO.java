package org.example.chat.dto;


public class MessageDTO {
    private String auteur;
    private String destinataire;
    private String message;

    public MessageDTO() {
    }
    //to do add some test to auteur and destinataire so they don't have espace between them
    public MessageDTO(String auteur, String destinataire, String message) {
        this.auteur = auteur;
        this.destinataire = destinataire;
        this.message = message;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public void setDestinataire(String destinataire) {
        this.destinataire = destinataire;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "MessageDTO{" + "auteur='" + auteur +
                '\'' + ", destinataire='" + destinataire +
                '\'' + ", message='" + message + '\'' + '}';
    }
}












































