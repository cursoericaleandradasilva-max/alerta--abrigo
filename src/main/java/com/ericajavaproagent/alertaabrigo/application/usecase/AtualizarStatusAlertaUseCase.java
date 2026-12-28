package com.ericajavaproagent.alertaabrigo.application.usecase;

import com.ericajavaproagent.alertaabrigo.domain.exception.RecursoNaoEncontradoException;
import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.model.StatusAlerta;
import com.ericajavaproagent.alertaabrigo.domain.port.AlertaRepositoryPort;
import com.ericajavaproagent.alertaabrigo.domain.port.NotificadorEmergenciaPort;

import java.util.UUID;

/**
 * Caso de Uso: Atualizar status na maquina de estados do alerta.
 */
public class AtualizarStatusAlertaUseCase {

    private final AlertaRepositoryPort alertaRepository;
    private final NotificadorEmergenciaPort notificador;

    public AtualizarStatusAlertaUseCase(AlertaRepositoryPort alertaRepository, NotificadorEmergenciaPort notificador) {
        this.alertaRepository = alertaRepository;
        this.notificador = notificador;
    }

    public Alerta executar(UUID alertaId, StatusAlerta novoStatus) {
        Alerta alerta = alertaRepository.buscarPorId(alertaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Alerta nao encontrado: " + alertaId));

        alerta.transicionarPara(novoStatus);
        alertaRepository.salvar(alerta);
        notificador.notificarAlerta(alerta, "Status atualizado para: " + novoStatus.getClass().getSimpleName());
        return alerta;
    }
}
