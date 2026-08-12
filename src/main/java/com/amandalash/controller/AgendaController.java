package com.amandalash.controller;

import com.amandalash.model.Agendamento;
import com.amandalash.service.AgendamentoService;
import com.amandalash.service.ClienteService;
import com.amandalash.service.ProcedimentoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Controller
@RequestMapping("/agenda")
public class AgendaController {

    private final AgendamentoService agendamentoService;
    private final ClienteService clienteService;
    private final ProcedimentoService procedimentoService;

    public AgendaController(AgendamentoService agendamentoService, ClienteService clienteService,
                             ProcedimentoService procedimentoService) {
        this.agendamentoService = agendamentoService;
        this.clienteService = clienteService;
        this.procedimentoService = procedimentoService;
    }

    @GetMapping
    public String ver(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
                       @RequestParam(required = false, defaultValue = "dia") String modo,
                       Model model) {
        LocalDate dataRef = data != null ? data : LocalDate.now();
        model.addAttribute("modo", modo);
        model.addAttribute("data", dataRef);
        model.addAttribute("hoje", LocalDate.now());

        if ("semana".equals(modo)) {
            LocalDate inicioSemana = dataRef.with(DayOfWeek.MONDAY);
            model.addAttribute("semana", agendamentoService.listarDaSemana(dataRef));
            model.addAttribute("inicioSemana", inicioSemana);
            model.addAttribute("semanaAnterior", dataRef.minusWeeks(1));
            model.addAttribute("semanaSeguinte", dataRef.plusWeeks(1));
        } else {
            model.addAttribute("agendamentos", agendamentoService.listarDoDia(dataRef));
            model.addAttribute("diaAnterior", dataRef.minusDays(1));
            model.addAttribute("diaSeguinte", dataRef.plusDays(1));
        }
        return "agenda";
    }

    @GetMapping("/novo")
    public String novoForm(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
                            @RequestParam(required = false) String hora,
                            Model model) {
        Agendamento agendamento = new Agendamento();
        LocalDate dataRef = data != null ? data : LocalDate.now();
        LocalTime horaRef = hora != null && !hora.isBlank() ? LocalTime.parse(hora) : LocalTime.of(9, 0);
        agendamento.setDataHora(LocalDateTime.of(dataRef, horaRef));
        model.addAttribute("agendamento", agendamento);
        model.addAttribute("modoEdicao", false);
        carregarListas(model);
        return "agenda-form";
    }

    @PostMapping("/novo")
    public String criar(@Valid @ModelAttribute("agendamento") Agendamento agendamento, BindingResult result,
                         Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicao", false);
            carregarListas(model);
            return "agenda-form";
        }
        agendamentoService.salvar(agendamento);
        redirectAttributes.addFlashAttribute("sucesso", "Agendamento criado com sucesso.");
        return "redirect:/agenda?data=" + agendamento.getDataHora().toLocalDate();
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("agendamento", agendamentoService.obterPorId(id));
        model.addAttribute("modoEdicao", true);
        carregarListas(model);
        return "agenda-form";
    }

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable Long id, @Valid @ModelAttribute("agendamento") Agendamento formAgendamento,
                          BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicao", true);
            carregarListas(model);
            return "agenda-form";
        }
        // Mantem status e valor cobrado ja registrados; a tela de agenda so edita
        // cliente, procedimento, data/hora e observacoes.
        Agendamento existente = agendamentoService.obterPorId(id);
        existente.setClienteId(formAgendamento.getClienteId());
        existente.setProcedimentoId(formAgendamento.getProcedimentoId());
        existente.setDataHora(formAgendamento.getDataHora());
        existente.setObservacoes(formAgendamento.getObservacoes());
        agendamentoService.salvar(existente);
        redirectAttributes.addFlashAttribute("sucesso", "Agendamento atualizado.");
        return "redirect:/agenda?data=" + existente.getDataHora().toLocalDate();
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, @RequestParam(required = false) String data,
                           RedirectAttributes redirectAttributes) {
        agendamentoService.excluir(id);
        redirectAttributes.addFlashAttribute("sucesso", "Agendamento removido.");
        return "redirect:/agenda" + (data != null && !data.isBlank() ? "?data=" + data : "");
    }

    private void carregarListas(Model model) {
        model.addAttribute("clientes", clienteService.listar());
        model.addAttribute("procedimentos", procedimentoService.listar());
    }
}
