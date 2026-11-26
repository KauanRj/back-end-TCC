
package com.tcc.back_end.Repository;

import com.tcc.back_end.Model.Team;
import com.tcc.back_end.Model.Enum.TipoAcesso;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class TeamRepository {

    private final JdbcTemplate jdbc;

    public TeamRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // LISTAR TODOS
    public List<Team> getListaTeam() {
        String sql = "SELECT * FROM team ORDER BY id";

        return jdbc.query(sql, (linha, numero) -> mapearTeam(linha));
    }

    // BUSCAR POR ID
    public Team buscarTeamPorId(Integer id) {
        String sql = "SELECT * FROM team WHERE id = ?";

        List<Team> resultado = jdbc.query(
                sql,
                (linha, numero) -> mapearTeam(linha),
                id
        );

        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // BUSCAR POR MATRICULA
    public Team buscarTeamPorMatricula(String matricula) {
        String sql = "SELECT * FROM team WHERE matricula = ?";

        List<Team> resultado = jdbc.query(
                sql,
                (linha, numero) -> mapearTeam(linha),
                matricula
        );

        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // BUSCAR POR CPF
    public Team buscarTeamPorCpf(String cpf) {
        String sql = "SELECT * FROM team WHERE cpf = ?";

        List<Team> resultado = jdbc.query(
                sql,
                (linha, numero) -> mapearTeam(linha),
                cpf
        );

        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // BUSCAR POR EMAIL
    public Team buscarTeamPorEmail(String email) {
        String sql = "SELECT * FROM team WHERE LOWER(email) = LOWER(?)";

        List<Team> resultado = jdbc.query(
                sql,
                (linha, numero) -> mapearTeam(linha),
                email
        );

        return resultado.isEmpty() ? null : resultado.get(0);
    }

    // CADASTRAR
    public String cadastrarTeam(Team team) {

        String sql = """
                INSERT INTO team (
                    matricula, nome, data_nascimento, cpf, status,
                    tipo_vinculo, cargo, setor, data_admissao,
                    jornada_semanal, telefone, email, endereco, senha,
                    tipo_acesso, acesso_ativo, foto_perfil,
                    ultimo_acesso, data_criacao_conta, data_alteracao_senha
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        jdbc.update(sql,
                team.getMatricula(),
                team.getNome(),
                team.getDataNascimento(),
                team.getCpf(),
                team.getStatus(),
                team.getTipoVinculo(),
                team.getCargo(),
                team.getSetor(),
                team.getDataAdmissao(),
                team.getJornadaSemanal(),
                team.getTelefone(),
                team.getEmail(),
                team.getEndereco(),
                team.getSenha(),
                team.getTipoAcesso().name(),
                team.isAcessoAtivo(),
                team.getFotoPerfil(),
                team.getUltimoAcesso(),
                team.getDataCriacaoConta(),
                team.getDataAlteracaoSenha()
        );

        return "Profissional cadastrado com sucesso!";
    }

    // ATUALIZAR
    public String updateTeam(Integer id, Team teamUpdate) {

        String sql = """
                UPDATE team SET
                    matricula = ?,
                    nome = ?,
                    data_nascimento = ?,
                    cpf = ?,
                    status = ?,
                    tipo_vinculo = ?,
                    cargo = ?,
                    setor = ?,
                    data_admissao = ?,
                    jornada_semanal = ?,
                    telefone = ?,
                    email = ?,
                    endereco = ?,
                    senha = ?,
                    tipo_acesso = ?,
                    acesso_ativo = ?,
                    foto_perfil = ?,
                    ultimo_acesso = ?,
                    data_criacao_conta = ?,
                    data_alteracao_senha = ?
                WHERE id = ?
                """;

        int linhas = jdbc.update(sql,
                teamUpdate.getMatricula(),
                teamUpdate.getNome(),
                teamUpdate.getDataNascimento(),
                teamUpdate.getCpf(),
                teamUpdate.getStatus(),
                teamUpdate.getTipoVinculo(),
                teamUpdate.getCargo(),
                teamUpdate.getSetor(),
                teamUpdate.getDataAdmissao(),
                teamUpdate.getJornadaSemanal(),
                teamUpdate.getTelefone(),
                teamUpdate.getEmail(),
                teamUpdate.getEndereco(),
                teamUpdate.getSenha(),
                teamUpdate.getTipoAcesso().name(),
                teamUpdate.isAcessoAtivo(),
                teamUpdate.getFotoPerfil(),
                teamUpdate.getUltimoAcesso(),
                teamUpdate.getDataCriacaoConta(),
                teamUpdate.getDataAlteracaoSenha(),
                id
        );

        return linhas > 0
                ? "Profissional atualizado com sucesso!"
                : "Profissional não encontrado!";
    }

    // DELETAR
    public String deleteTeam(Integer id) {

        String sql = "DELETE FROM team WHERE id = ?";

        int linhas = jdbc.update(sql, id);

        return linhas > 0
                ? "Profissional deletado com sucesso!"
                : "Profissional não encontrado!";
    }

    // ATUALIZAR DADOS DO PERFIL
    public String atualizarDadosPerfil(
            Integer id,
            String nome,
            String email,
            String telefone,
            String fotoPerfil) {

        String sql = """
                UPDATE team
                SET nome = ?, email = ?, telefone = ?, foto_perfil = ?
                WHERE id = ?
                """;

        int linhas = jdbc.update(
                sql, nome, email, telefone, fotoPerfil, id
        );

        return linhas > 0
                ? "Perfil atualizado com sucesso!"
                : "Profissional não encontrado!";
    }

    // MAPEAR RESULTADO DO SQL PARA OBJETO TEAM
    private Team mapearTeam(java.sql.ResultSet linha)
            throws java.sql.SQLException {

        Team team = new Team();

        team.setId(linha.getInt("id"));
        team.setMatricula(linha.getString("matricula"));
        team.setNome(linha.getString("nome"));

        team.setDataNascimento(
                linha.getObject("data_nascimento", LocalDate.class)
        );

        team.setCpf(linha.getString("cpf"));
        team.setStatus(linha.getString("status"));
        team.setTipoVinculo(linha.getString("tipo_vinculo"));
        team.setCargo(linha.getString("cargo"));
        team.setSetor(linha.getString("setor"));

        team.setDataAdmissao(
                linha.getObject("data_admissao", LocalDate.class)
        );

        team.setJornadaSemanal(linha.getInt("jornada_semanal"));
        team.setTelefone(linha.getString("telefone"));
        team.setEmail(linha.getString("email"));
        team.setEndereco(linha.getString("endereco"));
        team.setSenha(linha.getString("senha"));

        String tipo = linha.getString("tipo_acesso");

        if (tipo != null) {
            team.setTipoAcesso(TipoAcesso.valueOf(tipo));
        }

        team.setAcessoAtivo(linha.getBoolean("acesso_ativo"));
        team.setFotoPerfil(linha.getString("foto_perfil"));

        Timestamp ultimoAcesso = linha.getTimestamp("ultimo_acesso");
        if (ultimoAcesso != null) {
            team.setUltimoAcesso(ultimoAcesso.toLocalDateTime());
        }

        Timestamp criacao = linha.getTimestamp("data_criacao_conta");
        if (criacao != null) {
            team.setDataCriacaoConta(criacao.toLocalDateTime());
        }

        Timestamp alteracaoSenha = linha.getTimestamp("data_alteracao_senha");
        if (alteracaoSenha != null) {
            team.setDataAlteracaoSenha(alteracaoSenha.toLocalDateTime());
        }

        return team;
    }

    public String alterarAcesso(Integer id, boolean acessoAtivo) {

        String sql = "UPDATE team SET acesso_ativo = ? WHERE id = ?";

        int linhas = jdbc.update(sql, acessoAtivo, id);

        if (linhas > 0) {
            return acessoAtivo
                    ? "Acesso do profissional ativado!"
                    : "Acesso do profissional desativado!";
        }

        return "Não foi possível alterar o acesso do profissional!";
    }
}
