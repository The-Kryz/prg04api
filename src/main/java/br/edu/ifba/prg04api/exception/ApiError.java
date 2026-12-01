package br.edu.ifba.prg04api.exception;

import java.time.LocalDateTime;
import java.util.List;

/** Formato ÚNICO de erro devolvido por toda a API. */
public record ApiError(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<String> errors) {
}
