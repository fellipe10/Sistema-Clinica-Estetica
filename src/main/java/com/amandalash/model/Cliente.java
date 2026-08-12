package com.amandalash.model;

import jakarta.validation.constraints.NotBlank;

public class Cliente {

    private Long id;

    @NotBlank(message = "Informe o nome da cliente")
    private String nome;

    private String telefone;

    private String observacoes;

    public Cliente() {
    }

    public Cliente(Long id, String nome, String telefone, String observacoes) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.observacoes = observacoes;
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

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
