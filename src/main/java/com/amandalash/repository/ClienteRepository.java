package com.amandalash.repository;

import com.amandalash.model.Cliente;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class ClienteRepository {

    private final JdbcTemplate jdbc;

    public ClienteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static Cliente map(java.sql.ResultSet rs, int rowNum) throws java.sql.SQLException {
        return new Cliente(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("telefone"),
                rs.getString("observacoes")
        );
    }

    public List<Cliente> findAll() {
        return jdbc.query("SELECT * FROM cliente ORDER BY nome COLLATE NOCASE", ClienteRepository::map);
    }

    public List<Cliente> search(String termo) {
        String like = "%" + termo + "%";
        return jdbc.query(
                "SELECT * FROM cliente WHERE nome LIKE ? COLLATE NOCASE ORDER BY nome COLLATE NOCASE",
                ClienteRepository::map, like);
    }

    public Optional<Cliente> findById(Long id) {
        List<Cliente> result = jdbc.query("SELECT * FROM cliente WHERE id = ?", ClienteRepository::map, id);
        return result.stream().findFirst();
    }

    public Cliente save(Cliente cliente) {
        if (cliente.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbc.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(
                        "INSERT INTO cliente (nome, telefone, observacoes) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, cliente.getNome());
                ps.setString(2, cliente.getTelefone());
                ps.setString(3, cliente.getObservacoes());
                return ps;
            }, keyHolder);
            Number key = keyHolder.getKey();
            cliente.setId(key != null ? key.longValue() : null);
        } else {
            jdbc.update("UPDATE cliente SET nome = ?, telefone = ?, observacoes = ? WHERE id = ?",
                    cliente.getNome(), cliente.getTelefone(), cliente.getObservacoes(), cliente.getId());
        }
        return cliente;
    }

    public void deleteById(Long id) {
        jdbc.update("DELETE FROM cliente WHERE id = ?", id);
    }

    public long count() {
        Long total = jdbc.queryForObject("SELECT COUNT(*) FROM cliente", Long.class);
        return total != null ? total : 0L;
    }
}
