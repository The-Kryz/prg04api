package br.edu.ifba.prg04api.exception;

/** Lançada quando a operação conflita com dados existentes (ex.: e-mail repetido). Vira HTTP 409. */
public class ConflitoException extends RuntimeException {

    public ConflitoException(String mensagem) {
        super(mensagem);
    }
}
