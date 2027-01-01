package com.app.club.exception;

/** La ressource demandée n'existe pas (HTTP 404). */
public class NotFoundException extends BusinessException {

    public NotFoundException(String code, String message) {
        super(code, message);
    }
}
