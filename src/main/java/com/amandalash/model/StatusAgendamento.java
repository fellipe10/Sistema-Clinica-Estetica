package com.amandalash.model;

/**
 * Situacao de um agendamento.
 */
public enum StatusAgendamento {

    AGENDADO("Agendado", "info"),
    CONCLUIDO("Concluido", "success"),
    CANCELADO("Cancelado", "secondary"),
    FALTOU("Faltou", "danger");

    private final String label;
    private final String corBootstrap;

    StatusAgendamento(String label, String corBootstrap) {
        this.label = label;
        this.corBootstrap = corBootstrap;
    }

    public String getLabel() {
        return label;
    }

    /**
     * Nome da cor do Bootstrap (badge) usada para representar o status na tela.
     */
    public String getCorBootstrap() {
        return corBootstrap;
    }
}
