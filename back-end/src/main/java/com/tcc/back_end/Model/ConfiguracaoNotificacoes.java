package com.tcc.back_end.Model;

public class ConfiguracaoNotificacoes {

    private boolean presenca;
    private boolean atraso;
    private boolean falta;
    private boolean cartao;
    private boolean sistema;
    private boolean email;

    public ConfiguracaoNotificacoes(boolean presenca, boolean atraso,
                                    boolean falta, boolean cartao,
                                    boolean sistema, boolean email) {
        this.presenca = presenca;
        this.atraso = atraso;
        this.falta = falta;
        this.cartao = cartao;
        this.sistema = sistema;
        this.email = email;
    }

    public boolean isPresenca() {
        return presenca;
    }

    public void setPresenca(boolean presenca) {
        this.presenca = presenca;
    }

    public boolean isAtraso() {
        return atraso;
    }

    public void setAtraso(boolean atraso) {
        this.atraso = atraso;
    }

    public boolean isFalta() {
        return falta;
    }

    public void setFalta(boolean falta) {
        this.falta = falta;
    }

    public boolean isCartao() {
        return cartao;
    }

    public void setCartao(boolean cartao) {
        this.cartao = cartao;
    }

    public boolean isSistema() {
        return sistema;
    }

    public void setSistema(boolean sistema) {
        this.sistema = sistema;
    }

    public boolean isEmail() {
        return email;
    }

    public void setEmail(boolean email) {
        this.email = email;
    }
}