package com.tcc.back_end.DTO;

import com.tcc.back_end.Model.Enum.TipoAcesso;

public class LoginResponse {

    private String matricula;
    private String nome;
    private String email;
    private TipoAcesso tipoAcesso;

    public LoginResponse() {
    }

    public LoginResponse(String matricula, String nome, String email, TipoAcesso tipoAcesso) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.tipoAcesso = tipoAcesso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TipoAcesso getTipoAcesso() {
        return tipoAcesso;
    }

    public void setTipoAcesso(TipoAcesso tipoAcesso) {
        this.tipoAcesso = tipoAcesso;
    }
}