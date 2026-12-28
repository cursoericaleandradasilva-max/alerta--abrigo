package com.ericajavaproagent.alertaabrigo.application.usecase;

import com.ericajavaproagent.alertaabrigo.domain.exception.RecursoNaoEncontradoException;
import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.port.AlertaRepositoryPort;

import java.util.List;
import java.util.UUID;

/**
 * Caso de Uso: Consultar alertas de emergencia.
 */
public class ConsultarAlertasUseCase {

    private final AlertaRepositoryPort alertaRepository;

    public ConsultarAlertasUseCase(AlertaRepositoryPort alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public Alerta buscarPorId(UUID id) {
        return alertaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Alerta nao encontrado: " + id));
    }

    public List<Alerta> listarTodos() {
        return alertaRepository.listarTodos();
    }
}
