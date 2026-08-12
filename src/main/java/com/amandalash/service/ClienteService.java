package com.amandalash.service;

import com.amandalash.model.Cliente;
import com.amandalash.repository.ClienteRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public List<Cliente> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return listar();
        }
        return repository.search(termo.trim());
    }

    public Cliente obterPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cliente nao encontrada"));
    }

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public void excluir(Long id) {
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new OperacaoNaoPermitidaException(
                    "Nao e possivel excluir esta cliente: existem agendamentos vinculados a ela.");
        }
    }
}
