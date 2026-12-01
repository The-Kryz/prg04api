package br.edu.ifba.prg04api.exception;

/** Violação de regra de negócio / requisição inválida -> HTTP 400. */
public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
