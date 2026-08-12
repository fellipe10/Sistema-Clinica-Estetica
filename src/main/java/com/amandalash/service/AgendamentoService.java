package com.amandalash.service;

import com.amandalash.model.Agendamento;
import com.amandalash.model.AgendamentoView;
import com.amandalash.model.StatusAgendamento;
import com.amandalash.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;

    public AgendamentoService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public Agendamento obterPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Agendamento nao encontrado"));
    }

    public AgendamentoView obterViewPorId(Long id) {
        return repository.findViewById(id)
                .orElseThrow(() -> new NoSuchElementException("Agendamento nao encontrado"));
    }

    /** Todos os agendamentos de um dia especifico, ordenados por horario. */
    public List<AgendamentoView> listarDoDia(LocalDate dia) {
        return repository.findViewByRange(dia.atStartOfDay(), dia.plusDays(1).atStartOfDay());
    }

    /**
     * Agendamentos da semana (segunda a domingo) que contem o dia informado,
     * agrupados por dia, sempre com as 7 chaves presentes (mesmo vazias).
     */
    public Map<LocalDate, List<AgendamentoView>> listarDaSemana(LocalDate qualquerDiaDaSemana) {
        LocalDate inicioSemana = qualquerDiaDaSemana.with(DayOfWeek.MONDAY);
        LocalDate fimSemanaExclusivo = inicioSemana.plusDays(7);

        List<AgendamentoView> todos = repository.findViewByRange(
                inicioSemana.atStartOfDay(), fimSemanaExclusivo.atStartOfDay());

        Map<LocalDate, List<AgendamentoView>> porDia = new LinkedHashMap<>();
        for (int i = 0; i < 7; i++) {
            porDia.put(inicioSemana.plusDays(i), new java.util.ArrayList<>());
        }
        for (AgendamentoView view : todos) {
            LocalDate dia = view.getDataHora().toLocalDate();
            porDia.computeIfAbsent(dia, d -> new java.util.ArrayList<>()).add(view);
        }
        return porDia;
    }

    public Agendamento salvar(Agendamento agendamento) {
        return repository.save(agendamento);
    }

    /** Marca o agendamento como concluido, opcionalmente ajustando o valor cobrado. */
    public void marcarComoConcluido(Long id, BigDecimal valorCobrado) {
        repository.atualizarStatusEValor(id, StatusAgendamento.CONCLUIDO, valorCobrado);
    }

    public void atualizarStatus(Long id, StatusAgendamento status) {
        repository.atualizarStatus(id, status);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
