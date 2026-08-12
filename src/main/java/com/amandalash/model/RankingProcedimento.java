package com.amandalash.model;

import java.math.BigDecimal;

/**
 * Item do ranking de procedimentos que mais renderam em um periodo.
 */
public class RankingProcedimento {

    private final String nomeProcedimento;
    private final long quantidade;
    private final BigDecimal totalValor;

    public RankingProcedimento(String nomeProcedimento, long quantidade, BigDecimal totalValor) {
        this.nomeProcedimento = nomeProcedimento;
        this.quantidade = quantidade;
        this.totalValor = totalValor;
    }

    public String getNomeProcedimento() {
        return nomeProcedimento;
    }

    public long getQuantidade() {
        return quantidade;
    }

    public BigDecimal getTotalValor() {
        return totalValor;
    }
}
