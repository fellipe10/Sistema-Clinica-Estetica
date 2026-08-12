package com.amandalash.repository;

import com.amandalash.model.Agendamento;
import com.amandalash.model.AgendamentoView;
import com.amandalash.model.RankingProcedimento;
import com.amandalash.model.StatusAgendamento;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Repository
public class AgendamentoRepository {

    /** Formato usado para gravar/ler datas no SQLite (ordenavel como texto). */
    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private static final String SELECT_VIEW =
            "SELECT a.id AS a_id, a.cliente_id AS a_cliente_id, c.nome AS c_nome, c.telefone AS c_telefone, " +
            "a.procedimento_id AS a_procedimento_id, p.nome AS p_nome, p.duracao_minutos AS p_duracao, " +
            "a.data_hora AS a_data_hora, a.status AS a_status, a.valor_cobrado AS a_valor_cobrado, " +
            "p.valor_padrao AS p_valor_padrao, a.observacoes AS a_observacoes " +
            "FROM agendamento a " +
            "JOIN cliente c ON c.id = a.cliente_id " +
            "JOIN procedimento p ON p.id = a.procedimento_id ";

    private final JdbcTemplate jdbc;

    public AgendamentoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Agendamento> ENTITY_MAPPER = (rs, rowNum) -> {
        Agendamento a = new Agendamento();
        a.setId(rs.getLong("id"));
        a.setClienteId(rs.getLong("cliente_id"));
        a.setProcedimentoId(rs.getLong("procedimento_id"));
        a.setDataHora(LocalDateTime.parse(rs.getString("data_hora"), FORMATO));
        a.setStatus(StatusAgendamento.valueOf(rs.getString("status")));
        double valor = rs.getDouble("valor_cobrado");
        a.setValorCobrado(rs.wasNull() ? null : BigDecimal.valueOf(valor));
        a.setObservacoes(rs.getString("observacoes"));
        return a;
    };

    private static final RowMapper<AgendamentoView> VIEW_MAPPER = (rs, rowNum) -> {
        AgendamentoView v = new AgendamentoView();
        v.setId(rs.getLong("a_id"));
        v.setClienteId(rs.getLong("a_cliente_id"));
        v.setClienteNome(rs.getString("c_nome"));
        v.setClienteTelefone(rs.getString("c_telefone"));
        v.setProcedimentoId(rs.getLong("a_procedimento_id"));
        v.setProcedimentoNome(rs.getString("p_nome"));
        v.setProcedimentoDuracaoMinutos(rs.getInt("p_duracao"));
        v.setDataHora(LocalDateTime.parse(rs.getString("a_data_hora"), FORMATO));
        v.setStatus(StatusAgendamento.valueOf(rs.getString("a_status")));
        double valorCobrado = rs.getDouble("a_valor_cobrado");
        v.setValorCobrado(rs.wasNull() ? null : BigDecimal.valueOf(valorCobrado));
        v.setValorPadrao(BigDecimal.valueOf(rs.getDouble("p_valor_padrao")));
        v.setObservacoes(rs.getString("a_observacoes"));
        return v;
    };

    public Optional<Agendamento> findById(Long id) {
        List<Agendamento> result = jdbc.query("SELECT * FROM agendamento WHERE id = ?", ENTITY_MAPPER, id);
        return result.stream().findFirst();
    }

    public Optional<AgendamentoView> findViewById(Long id) {
        List<AgendamentoView> result = jdbc.query(SELECT_VIEW + " WHERE a.id = ?", VIEW_MAPPER, id);
        return result.stream().findFirst();
    }

    public List<AgendamentoView> findViewByRange(LocalDateTime inicio, LocalDateTime fimExclusivo) {
        return jdbc.query(SELECT_VIEW + " WHERE a.data_hora >= ? AND a.data_hora < ? ORDER BY a.data_hora ASC",
                VIEW_MAPPER, inicio.format(FORMATO), fimExclusivo.format(FORMATO));
    }

    public List<AgendamentoView> findProximos(LocalDateTime apartirDe, int limite) {
        return jdbc.query(SELECT_VIEW + " WHERE a.data_hora >= ? AND a.status = 'AGENDADO' " +
                        "ORDER BY a.data_hora ASC LIMIT ?",
                VIEW_MAPPER, apartirDe.format(FORMATO), limite);
    }

    public Agendamento save(Agendamento agendamento) {
        if (agendamento.getStatus() == null) {
            agendamento.setStatus(StatusAgendamento.AGENDADO);
        }
        if (agendamento.getId() == null) {
            KeyHolder keyHolder = new GeneratedKeyHolder();
            jdbc.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(
                        "INSERT INTO agendamento (cliente_id, procedimento_id, data_hora, status, valor_cobrado, observacoes) " +
                        "VALUES (?, ?, ?, ?, ?, ?)",
                        Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1, agendamento.getClienteId());
                ps.setLong(2, agendamento.getProcedimentoId());
                ps.setString(3, agendamento.getDataHora().format(FORMATO));
                ps.setString(4, agendamento.getStatus().name());
                if (agendamento.getValorCobrado() != null) {
                    ps.setDouble(5, agendamento.getValorCobrado().doubleValue());
                } else {
                    ps.setNull(5, java.sql.Types.REAL);
                }
                ps.setString(6, agendamento.getObservacoes());
                return ps;
            }, keyHolder);
            Number key = keyHolder.getKey();
            agendamento.setId(key != null ? key.longValue() : null);
        } else {
            jdbc.update("UPDATE agendamento SET cliente_id = ?, procedimento_id = ?, data_hora = ?, status = ?, " +
                            "valor_cobrado = ?, observacoes = ? WHERE id = ?",
                    agendamento.getClienteId(), agendamento.getProcedimentoId(),
                    agendamento.getDataHora().format(FORMATO), agendamento.getStatus().name(),
                    agendamento.getValorCobrado() != null ? agendamento.getValorCobrado().doubleValue() : null,
                    agendamento.getObservacoes(), agendamento.getId());
        }
        return agendamento;
    }

    public void atualizarStatusEValor(Long id, StatusAgendamento status, BigDecimal valorCobrado) {
        jdbc.update("UPDATE agendamento SET status = ?, valor_cobrado = ? WHERE id = ?",
                status.name(), valorCobrado != null ? valorCobrado.doubleValue() : null, id);
    }

    public void atualizarStatus(Long id, StatusAgendamento status) {
        jdbc.update("UPDATE agendamento SET status = ? WHERE id = ?", status.name(), id);
    }

    public void deleteById(Long id) {
        jdbc.update("DELETE FROM agendamento WHERE id = ?", id);
    }

    public BigDecimal somaConcluidoEntre(LocalDateTime inicio, LocalDateTime fimExclusivo) {
        Double total = jdbc.queryForObject(
                "SELECT COALESCE(SUM(COALESCE(a.valor_cobrado, p.valor_padrao)), 0) " +
                        "FROM agendamento a JOIN procedimento p ON p.id = a.procedimento_id " +
                        "WHERE a.status = 'CONCLUIDO' AND a.data_hora >= ? AND a.data_hora < ?",
                Double.class, inicio.format(FORMATO), fimExclusivo.format(FORMATO));
        return BigDecimal.valueOf(total != null ? total : 0);
    }

    public long contarConcluidoEntre(LocalDateTime inicio, LocalDateTime fimExclusivo) {
        Long total = jdbc.queryForObject(
                "SELECT COUNT(*) FROM agendamento WHERE status = 'CONCLUIDO' AND data_hora >= ? AND data_hora < ?",
                Long.class, inicio.format(FORMATO), fimExclusivo.format(FORMATO));
        return total != null ? total : 0L;
    }

    public List<RankingProcedimento> rankingProcedimentosEntre(LocalDateTime inicio, LocalDateTime fimExclusivo) {
        return jdbc.query(
                "SELECT p.nome AS nome, COUNT(*) AS quantidade, " +
                        "SUM(COALESCE(a.valor_cobrado, p.valor_padrao)) AS total_valor " +
                        "FROM agendamento a JOIN procedimento p ON p.id = a.procedimento_id " +
                        "WHERE a.status = 'CONCLUIDO' AND a.data_hora >= ? AND a.data_hora < ? " +
                        "GROUP BY p.id, p.nome ORDER BY total_valor DESC",
                (rs, rowNum) -> new RankingProcedimento(
                        rs.getString("nome"),
                        rs.getLong("quantidade"),
                        BigDecimal.valueOf(rs.getDouble("total_valor"))
                ),
                inicio.format(FORMATO), fimExclusivo.format(FORMATO));
    }
}
