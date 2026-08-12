package com.amandalash.service;

/**
 * Erro de negocio "amigavel" para mostrar diretamente na tela
 * (ex: tentar excluir uma cliente que tem agendamentos vinculados).
 */
public class OperacaoNaoPermitidaException extends RuntimeException {

    public OperacaoNaoPermitidaException(String message) {
        super(message);
    }
}
