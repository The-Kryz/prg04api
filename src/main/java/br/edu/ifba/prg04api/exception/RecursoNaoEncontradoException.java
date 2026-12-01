package br.edu.ifba.prg04api.exception;

/** Lançada quando o recurso pedido não existe. Vira HTTP 404. */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
