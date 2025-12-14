package com.gestionprojetagile.projetpgile.web.exceptions;

public class EpicNotFoundException extends RuntimeException {
    public EpicNotFoundException(String message) {
        super(message);
    }
}
