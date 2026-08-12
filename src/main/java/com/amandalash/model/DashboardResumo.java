package com.amandalash.model;

import java.math.BigDecimal;
import java.util.List;

/**
 * Numeros consolidados exibidos no dashboard.
 */
public class DashboardResumo {

    private BigDecimal ganhoHoje = BigDecimal.ZERO;
    private BigDecimal ganhoSemana = BigDecimal.ZERO;
    private BigDecimal ganhoMes = BigDecimal.ZERO;

    private long atendimentosHoje;
    private long atendimentosSemana;
    private long atendimentosMes;

    private List<RankingProcedimento> rankingMes;
    private List<AgendamentoView> proximosAgendamentos;

    public BigDecimal getGanhoHoje() {
        return ganhoHoje;
    }

    public void setGanhoHoje(BigDecimal ganhoHoje) {
        this.ganhoHoje = ganhoHoje;
    }

    public BigDecimal getGanhoSemana() {
        return ganhoSemana;
    }

    public void setGanhoSemana(BigDecimal ganhoSemana) {
        this.ganhoSemana = ganhoSemana;
    }

    public BigDecimal getGanhoMes() {
        return ganhoMes;
    }

    public void setGanhoMes(BigDecimal ganhoMes) {
        this.ganhoMes = ganhoMes;
    }

    public long getAtendimentosHoje() {
        return atendimentosHoje;
    }

    public void setAtendimentosHoje(long atendimentosHoje) {
        this.atendimentosHoje = atendimentosHoje;
    }

    public long getAtendimentosSemana() {
        return atendimentosSemana;
    }

    public void setAtendimentosSemana(long atendimentosSemana) {
        this.atendimentosSemana = atendimentosSemana;
    }

    public long getAtendimentosMes() {
        return atendimentosMes;
    }

    public void setAtendimentosMes(long atendimentosMes) {
        this.atendimentosMes = atendimentosMes;
    }

    public List<RankingProcedimento> getRankingMes() {
        return rankingMes;
    }

    public void setRankingMes(List<RankingProcedimento> rankingMes) {
        this.rankingMes = rankingMes;
    }

    public List<AgendamentoView> getProximosAgendamentos() {
        return proximosAgendamentos;
    }

    public void setProximosAgendamentos(List<AgendamentoView> proximosAgendamentos) {
        this.proximosAgendamentos = proximosAgendamentos;
    }
}
