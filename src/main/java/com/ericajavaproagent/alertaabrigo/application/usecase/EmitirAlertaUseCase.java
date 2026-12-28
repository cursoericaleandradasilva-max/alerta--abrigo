package com.ericajavaproagent.alertaabrigo.application.usecase;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;
import com.ericajavaproagent.alertaabrigo.domain.port.AlertaRepositoryPort;
import com.ericajavaproagent.alertaabrigo.domain.port.NotificadorEmergenciaPort;

/**
 * Caso de Uso: Emitir novo alerta de emergencia.
 */
public class EmitirAlertaUseCase {

    private final AlertaRepositoryPort alertaRepository;
    private final NotificadorEmergenciaPort notificador;

    public EmitirAlertaUseCase(AlertaRepositoryPort alertaRepository, NotificadorEmergenciaPort notificador) {
        this.alertaRepository = alertaRepository;
        this.notificador = notificador;
    }

    public Alerta executar(TipoAlerta tipo, NivelGravidade gravidade, String regiao, String descricao) {
        Alerta alerta = Alerta.emitir(tipo, gravidade, regiao, descricao);
        alertaRepository.salvar(alerta);
        notificador.notificarAlerta(alerta, "Novo alerta emitido para a regiao: " + alerta.getRegiao());
        return alerta;
    }
}
