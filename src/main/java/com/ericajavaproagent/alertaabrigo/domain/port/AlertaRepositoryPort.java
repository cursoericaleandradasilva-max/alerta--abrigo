package com.ericajavaproagent.alertaabrigo.domain.port;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Output Port para persistencia de alertas.
 */
public interface AlertaRepositoryPort {

    void salvar(Alerta alerta);

    Optional<Alerta> buscarPorId(UUID id);

    List<Alerta> listarTodos();
}
