package com.amandalash.repository;

import com.amandalash.model.Procedimento;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class ProcedimentoRepository {

    private final JdbcTemplate jdbc;

    public ProcedimentoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static Procedimento map(java.sql.ResultSet rs, int rowNum) throws java.sql.SQLException {
        return new Procedimento(
                rs.getLong("id"),
                rs.getString("nome"),
                BigDecimal.valueOf(rs.getDouble("valor_padrao")),
                rs.getInt("duracao_minutos")
        );
    }

    public List<Procedimento> findAll() {
        return jdbc.query("SELECT * FROM procedimento ORDER BY nome COLLATE NOCASE", ProcedimentoRepository::map);
    }

    public Optional<Procedimento> findById(Long id) {
        List<Procedimento> result = jdbc.query("SELECT * FROM procedimento WHERE id = ?", ProcedimentoRepository::map, id);
        return result.stream().findFirst();
    }

    public Procedimento save(Procedimento procedimento) {
        if (procedimento.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbc.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(
                        "INSERT INTO procedimento (nome, valor_padrao, duracao_minutos) VALUES (?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, procedimento.getNome());
                ps.setDouble(2, procedimento.getValorPadrao().doubleValue());
                ps.setInt(3, procedimento.getDuracaoMinutos());
                return ps;
            }, keyHolder);
            Number key = keyHolder.getKey();
            procedimento.setId(key != null ? key.longValue() : null);
        } else {
            jdbc.update("UPDATE procedimento SET nome = ?, valor_padrao = ?, duracao_minutos = ? WHERE id = ?",
                    procedimento.getNome(), procedimento.getValorPadrao().doubleValue(),
                    procedimento.getDuracaoMinutos(), procedimento.getId());
        }
        return procedimento;
    }

    public void deleteById(Long id) {
        jdbc.update("DELETE FROM procedimento WHERE id = ?", id);
    }

    public long count() {
        Long total = jdbc.queryForObject("SELECT COUNT(*) FROM procedimento", Long.class);
        return total != null ? total : 0L;
    }
}
