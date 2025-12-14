package com.gestionprojetagile.projetpgile.web.exceptions;

public class UserStoryNotFoundException extends RuntimeException {
    public UserStoryNotFoundException(String message) {
        super(message);
    }
}
