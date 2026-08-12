package com.amandalash.controller;

import com.amandalash.model.AgendamentoView;
import com.amandalash.model.StatusAgendamento;
import com.amandalash.service.AgendamentoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
@RequestMapping("/atendimentos")
public class AtendimentosController {

    private final AgendamentoService agendamentoService;

    public AtendimentosController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
                          Model model) {
        LocalDate dataRef = data != null ? data : LocalDate.now();
        model.addAttribute("data", dataRef);
        model.addAttribute("hoje", LocalDate.now());
        model.addAttribute("diaAnterior", dataRef.minusDays(1));
        model.addAttribute("diaSeguinte", dataRef.plusDays(1));
        model.addAttribute("agendamentos", agendamentoService.listarDoDia(dataRef));
        return "atendimentos";
    }

    @PostMapping("/{id}/concluir")
    public String concluir(@PathVariable Long id,
                            @RequestParam(required = false) BigDecimal valorCobrado,
                            @RequestParam(required = false) String data,
                            RedirectAttributes redirectAttributes) {
        BigDecimal valor = valorCobrado;
        if (valor == null) {
            AgendamentoView view = agendamentoService.obterViewPorId(id);
            valor = view.getValorPadrao();
        }
        agendamentoService.marcarComoConcluido(id, valor);
        redirectAttributes.addFlashAttribute("sucesso", "Atendimento marcado como concluido.");
        return "redirect:/atendimentos" + (data != null && !data.isBlank() ? "?data=" + data : "");
    }

    @PostMapping("/{id}/status")
    public String mudarStatus(@PathVariable Long id, @RequestParam StatusAgendamento status,
                               @RequestParam(required = false) String data,
                               RedirectAttributes redirectAttributes) {
        agendamentoService.atualizarStatus(id, status);
        redirectAttributes.addFlashAttribute("sucesso", "Status atualizado para " + status.getLabel() + ".");
        return "redirect:/atendimentos" + (data != null && !data.isBlank() ? "?data=" + data : "");
    }
}
