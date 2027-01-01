package com.app.club.exception;

/** L'opération contredit une donnée déjà enregistrée (HTTP 409). */
public class ConflictException extends BusinessException {

    public ConflictException(String code, String message) {
        super(code, message);
    }
}
