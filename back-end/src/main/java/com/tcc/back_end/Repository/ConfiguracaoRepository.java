
package com.tcc.back_end.Repository;

import com.tcc.back_end.Model.ConfiguracaoGeral;
import com.tcc.back_end.Model.ConfiguracaoRFID;
import com.tcc.back_end.Model.ConfiguracaoNotificacoes;
import com.tcc.back_end.Model.RegrasEscola;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;

@Repository
public class ConfiguracaoRepository {

    private RegrasEscola regrasEscola =
            new RegrasEscola(LocalTime.of(7, 10), 2026, "Matutino");

    private ConfiguracaoGeral configuracaoGeral =
            new ConfiguracaoGeral("auto", "pt-BR");

    private ConfiguracaoNotificacoes configuracaoNotificacoes =
            new ConfiguracaoNotificacoes(true, true, true, false, true, false);

    private ConfiguracaoRFID configuracaoRFID =
            new ConfiguracaoRFID(true);


    // REGRAS DA ESCOLA

    public RegrasEscola getRegrasEscola() {
        return regrasEscola;
    }

    public void salvarRegrasEscola(RegrasEscola regrasEscola) {
        this.regrasEscola = regrasEscola;
    }


    // CONFIGURAÇÃO GERAL

    public ConfiguracaoGeral getConfiguracaoGeral() {
        return configuracaoGeral;
    }

    public void salvarConfiguracaoGeral(ConfiguracaoGeral configuracaoGeral) {
        this.configuracaoGeral = configuracaoGeral;
    }


    // CONFIGURAÇÃO DE NOTIFICAÇÕES

    public ConfiguracaoNotificacoes getConfiguracaoNotificacoes() {
        return configuracaoNotificacoes;
    }

    public void salvarConfiguracaoNotificacoes(
            ConfiguracaoNotificacoes configuracaoNotificacoes) {
        this.configuracaoNotificacoes = configuracaoNotificacoes;
    }


    // CONFIGURAÇÃO RFID

    public ConfiguracaoRFID getConfiguracaoRFID() {
        return configuracaoRFID;
    }

    public void salvarConfiguracaoRFID(ConfiguracaoRFID configuracaoRFID) {
        this.configuracaoRFID = configuracaoRFID;
    }
}
