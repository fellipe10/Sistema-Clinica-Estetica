package com.amandalash.service;

import com.amandalash.model.DashboardResumo;
import com.amandalash.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DashboardService {

    private final AgendamentoRepository repository;

    public DashboardService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public DashboardResumo montarResumo() {
        LocalDate hoje = LocalDate.now();

        LocalDateTime inicioHoje = hoje.atStartOfDay();
        LocalDateTime fimHoje = hoje.plusDays(1).atStartOfDay();

        LocalDate inicioSemanaData = hoje.with(DayOfWeek.MONDAY);
        LocalDateTime inicioSemana = inicioSemanaData.atStartOfDay();
        LocalDateTime fimSemana = inicioSemanaData.plusDays(7).atStartOfDay();

        LocalDate inicioMesData = hoje.withDayOfMonth(1);
        LocalDateTime inicioMes = inicioMesData.atStartOfDay();
        LocalDateTime fimMes = inicioMesData.plusMonths(1).atStartOfDay();

        DashboardResumo resumo = new DashboardResumo();
        resumo.setGanhoHoje(repository.somaConcluidoEntre(inicioHoje, fimHoje));
        resumo.setGanhoSemana(repository.somaConcluidoEntre(inicioSemana, fimSemana));
        resumo.setGanhoMes(repository.somaConcluidoEntre(inicioMes, fimMes));

        resumo.setAtendimentosHoje(repository.contarConcluidoEntre(inicioHoje, fimHoje));
        resumo.setAtendimentosSemana(repository.contarConcluidoEntre(inicioSemana, fimSemana));
        resumo.setAtendimentosMes(repository.contarConcluidoEntre(inicioMes, fimMes));

        resumo.setRankingMes(repository.rankingProcedimentosEntre(inicioMes, fimMes));
        resumo.setProximosAgendamentos(repository.findProximos(LocalDateTime.now(), 5));

        return resumo;
    }
}
