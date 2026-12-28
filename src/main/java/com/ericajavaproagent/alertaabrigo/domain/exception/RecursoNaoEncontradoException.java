package com.ericajavaproagent.alertaabrigo.domain.exception;

/**
 * Excecao semantica de dominio para recursos inexistentes.
 */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
