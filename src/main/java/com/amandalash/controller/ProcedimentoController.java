package com.amandalash.controller;

import com.amandalash.model.Procedimento;
import com.amandalash.service.OperacaoNaoPermitidaException;
import com.amandalash.service.ProcedimentoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/procedimentos")
public class ProcedimentoController {

    private final ProcedimentoService procedimentoService;

    public ProcedimentoController(ProcedimentoService procedimentoService) {
        this.procedimentoService = procedimentoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("procedimentos", procedimentoService.listar());
        return "procedimentos/list";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("procedimento", new Procedimento());
        return "procedimentos/form";
    }

    @PostMapping("/novo")
    public String criar(@Valid @ModelAttribute("procedimento") Procedimento procedimento, BindingResult result,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "procedimentos/form";
        }
        procedimentoService.salvar(procedimento);
        redirectAttributes.addFlashAttribute("sucesso", "Procedimento cadastrado com sucesso.");
        return "redirect:/procedimentos";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("procedimento", procedimentoService.obterPorId(id));
        return "procedimentos/form";
    }

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable Long id, @Valid @ModelAttribute("procedimento") Procedimento procedimento,
                          BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "procedimentos/form";
        }
        procedimento.setId(id);
        procedimentoService.salvar(procedimento);
        redirectAttributes.addFlashAttribute("sucesso", "Procedimento atualizado.");
        return "redirect:/procedimentos";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            procedimentoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Procedimento excluido.");
        } catch (OperacaoNaoPermitidaException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/procedimentos";
    }
}
