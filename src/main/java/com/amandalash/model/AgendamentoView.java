package com.amandalash.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa um agendamento ja "achatado" com os dados da cliente e do
 * procedimento, prontos para exibicao nas telas de agenda e atendimentos.
 * Evita ficar fazendo N+1 consultas nas paginas.
 */
public class AgendamentoView {

    private Long id;
    private Long clienteId;
    private String clienteNome;
    private String clienteTelefone;
    private Long procedimentoId;
    private String procedimentoNome;
    private Integer procedimentoDuracaoMinutos;
    private LocalDateTime dataHora;
    private StatusAgendamento status;
    private BigDecimal valorCobrado;
    private BigDecimal valorPadrao;
    private String observacoes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public String getClienteTelefone() {
        return clienteTelefone;
    }

    public void setClienteTelefone(String clienteTelefone) {
        this.clienteTelefone = clienteTelefone;
    }

    public Long getProcedimentoId() {
        return procedimentoId;
    }

    public void setProcedimentoId(Long procedimentoId) {
        this.procedimentoId = procedimentoId;
    }

    public String getProcedimentoNome() {
        return procedimentoNome;
    }

    public void setProcedimentoNome(String procedimentoNome) {
        this.procedimentoNome = procedimentoNome;
    }

    public Integer getProcedimentoDuracaoMinutos() {
        return procedimentoDuracaoMinutos;
    }

    public void setProcedimentoDuracaoMinutos(Integer procedimentoDuracaoMinutos) {
        this.procedimentoDuracaoMinutos = procedimentoDuracaoMinutos;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public void setStatus(StatusAgendamento status) {
        this.status = status;
    }

    public BigDecimal getValorCobrado() {
        return valorCobrado;
    }

    public void setValorCobrado(BigDecimal valorCobrado) {
        this.valorCobrado = valorCobrado;
    }

    public BigDecimal getValorPadrao() {
        return valorPadrao;
    }

    public void setValorPadrao(BigDecimal valorPadrao) {
        this.valorPadrao = valorPadrao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    /**
     * Valor a exibir: o cobrado, se ja definido; senao o valor padrao do procedimento.
     */
    public BigDecimal getValorExibicao() {
        return valorCobrado != null ? valorCobrado : valorPadrao;
    }
}
