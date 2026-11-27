
package com.tcc.back_end.Repository;

import com.tcc.back_end.Model.Turma;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TurmaRepository {

    private final JdbcTemplate jdbc;

    public TurmaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Turma> getListaDeTurma() {

        String sql = """
                SELECT id, nome, curso, turno
                FROM turma
                ORDER BY id
                """;

        return jdbc.query(sql, (rs, rowNum) -> {

            Turma turma = new Turma();

            turma.setId(rs.getInt("id"));
            turma.setNome(rs.getString("nome"));
            turma.setCurso(rs.getString("curso"));
            turma.setTurno(rs.getString("turno"));

            return turma;
        });
    }

    public String CadastrarTurma(Turma turma) {

        String sql = """
                INSERT INTO turma (nome, curso, turno)
                VALUES (?, ?, ?)
                """;

        jdbc.update(
                sql,
                turma.getNome(),
                turma.getCurso(),
                turma.getTurno()
        );

        return "Turma cadastrada com sucesso!";
    }

    public Turma BuscarTurma(Integer id) {

        String sql = """
                SELECT id, nome, curso, turno
                FROM turma
                WHERE id = ?
                """;

        List<Turma> resultado = jdbc.query(sql, (rs, rowNum) -> {

            Turma turma = new Turma();

            turma.setId(rs.getInt("id"));
            turma.setNome(rs.getString("nome"));
            turma.setCurso(rs.getString("curso"));
            turma.setTurno(rs.getString("turno"));

            return turma;

        }, id);

        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public String updateTurma(Integer id, Turma turmaUpdate) {

        String sql = """
                UPDATE turma
                SET nome = ?, curso = ?, turno = ?
                WHERE id = ?
                """;

        int linhas = jdbc.update(
                sql,
                turmaUpdate.getNome(),
                turmaUpdate.getCurso(),
                turmaUpdate.getTurno(),
                id
        );

        if (linhas == 0) {
            return "Turma não encontrada.";
        }

        return "Dados da turma atualizados!";
    }

    public String deleteTurma(Integer id) {

        String sql = "DELETE FROM turma WHERE id = ?";

        int linhas = jdbc.update(sql, id);

        if (linhas == 0) {
            return "Turma não encontrada";
        }

        return "Turma deletada com sucesso!";
    }
}
