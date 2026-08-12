package com.amandalash.service;

import com.amandalash.model.Procedimento;
import com.amandalash.repository.ProcedimentoRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProcedimentoService {

    private final ProcedimentoRepository repository;

    public ProcedimentoService(ProcedimentoRepository repository) {
        this.repository = repository;
    }

    public List<Procedimento> listar() {
        return repository.findAll();
    }

    public Procedimento obterPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Procedimento nao encontrado"));
    }

    public Procedimento salvar(Procedimento procedimento) {
        return repository.save(procedimento);
    }

    public void excluir(Long id) {
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new OperacaoNaoPermitidaException(
                    "Nao e possivel excluir este procedimento: existem agendamentos vinculados a ele.");
        }
    }
}
