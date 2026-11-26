
package com.tcc.back_end.DTO;

import com.tcc.back_end.Model.Team;
import com.tcc.back_end.Model.Enum.TipoAcesso;

public class TeamResponseDTO {

    private Integer id;
    private String matricula;
    private String nome;
    private String email;
    private String cargo;
    private String setor;
    private TipoAcesso tipoAcesso;
    private String status;
    private String telefone;

    public TeamResponseDTO(Team team) {
        this.id = team.getId();
        this.matricula = team.getMatricula();
        this.nome = team.getNome();
        this.email = team.getEmail();
        this.cargo = team.getCargo();
        this.setor = team.getSetor();
        this.tipoAcesso = team.getTipoAcesso();
        this.status = team.getStatus();
        this.telefone = team.getTelefone();
    }

    public Integer getId() {
        return id;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCargo() {
        return cargo;
    }

    public String getSetor() {
        return setor;
    }

    public TipoAcesso getTipoAcesso() {
        return tipoAcesso;
    }

    public String getStatus() {
        return status;
    }

    public String getTelefone() {
        return telefone;
    }
}
