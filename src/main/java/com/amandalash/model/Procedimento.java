package com.amandalash.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class Procedimento {

    private Long id;

    @NotBlank(message = "Informe o nome do procedimento")
    private String nome;

    @NotNull(message = "Informe o valor padrao")
    @Positive(message = "O valor deve ser maior que zero")
    private BigDecimal valorPadrao;

    @NotNull(message = "Informe a duracao estimada")
    @Positive(message = "A duracao deve ser maior que zero")
    private Integer duracaoMinutos;

    public Procedimento() {
    }

    public Procedimento(Long id, String nome, BigDecimal valorPadrao, Integer duracaoMinutos) {
        this.id = id;
        this.nome = nome;
        this.valorPadrao = valorPadrao;
        this.duracaoMinutos = duracaoMinutos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getValorPadrao() {
        return valorPadrao;
    }

    public void setValorPadrao(BigDecimal valorPadrao) {
        this.valorPadrao = valorPadrao;
    }

    public Integer getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(Integer duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }
}
