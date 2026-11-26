package com.tcc.back_end.Service;

import com.tcc.back_end.Model.Team;
import com.tcc.back_end.Repository.TeamRepository;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final TeamRepository teamRepository;

    public LoginService(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    public Team autenticar(String identificador, String senha) {

        if (identificador == null || identificador.isBlank()) {
            throw new RuntimeException("Informe a matrícula ou o e-mail.");
        }

        if (senha == null || senha.isBlank()) {
            throw new RuntimeException("Informe a senha.");
        }

        Team team;

        if (identificador.contains("@")) {
            team = teamRepository.buscarTeamPorEmail(identificador);
        } else {
            team = teamRepository.buscarTeamPorMatricula(identificador);
        }

        if (team == null) {
            throw new RuntimeException("Usuário não encontrado.");
        }

        if (!team.isAcessoAtivo()) {
            throw new RuntimeException("Acesso desativado.");
        }

        if (!team.getSenha().equals(senha)) {
            throw new RuntimeException("Senha incorreta.");
        }

        return team;
    }
}