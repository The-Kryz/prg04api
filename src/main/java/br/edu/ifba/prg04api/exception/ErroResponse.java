package br.edu.ifba.prg04api.exception;

import java.time.LocalDateTime;
import java.util.List;

/** Corpo padronizado de TODA resposta de erro da API. */
public record ErroResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<String> details) {
}
