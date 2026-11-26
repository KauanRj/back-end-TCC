
package com.tcc.back_end.Service;

import com.tcc.back_end.Model.ConfiguracaoGeral;
import com.tcc.back_end.Model.ConfiguracaoRFID;
import com.tcc.back_end.Model.ConfiguracaoNotificacoes;
import com.tcc.back_end.Model.RegrasEscola;
import com.tcc.back_end.Repository.ConfiguracaoRepository;
import org.springframework.stereotype.Service;

@Service
public class ConfiguracaoService {

    private final ConfiguracaoRepository configuracaoRepository;

    public ConfiguracaoService(ConfiguracaoRepository configuracaoRepository) {
        this.configuracaoRepository = configuracaoRepository;
    }


    // REGRAS DA ESCOLA

    public RegrasEscola buscarRegrasEscola() {
        return configuracaoRepository.getRegrasEscola();
    }

    public String salvarRegrasEscola(RegrasEscola regras) {
        if (regras == null) {
            return "Regras não informadas.";
        }

        configuracaoRepository.salvarRegrasEscola(regras);
        return "Regras da escola atualizadas com sucesso.";
    }


    // CONFIGURAÇÃO GERAL

    public ConfiguracaoGeral buscarConfiguracaoGeral() {
        return configuracaoRepository.getConfiguracaoGeral();
    }

    public String salvarConfiguracaoGeral(ConfiguracaoGeral config) {
        if (config == null) {
            return "Configuração geral não informada.";
        }

        configuracaoRepository.salvarConfiguracaoGeral(config);
        return "Configuração geral atualizada com sucesso.";
    }


    // CONFIGURAÇÃO DE NOTIFICAÇÕES

    public ConfiguracaoNotificacoes buscarNotificacoes() {
        return configuracaoRepository.getConfiguracaoNotificacoes();
    }

    public String salvarNotificacoes(ConfiguracaoNotificacoes notificacoes) {
        if (notificacoes == null) {
            return "Configurações de notificações não informadas.";
        }

        configuracaoRepository.salvarConfiguracaoNotificacoes(notificacoes);
        return "Configurações de notificações atualizadas com sucesso.";
    }


    // CONFIGURAÇÃO RFID

    public ConfiguracaoRFID buscarConfiguracaoRFID() {
        return configuracaoRepository.getConfiguracaoRFID();
    }

    public String salvarConfiguracaoRFID(ConfiguracaoRFID rfid) {
        if (rfid == null) {
            return "Configuração RFID não informada.";
        }

        configuracaoRepository.salvarConfiguracaoRFID(rfid);
        return "Configuração RFID atualizada com sucesso.";
    }
}
