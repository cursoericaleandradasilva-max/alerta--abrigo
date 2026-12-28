package com.ericajavaproagent.alertaabrigo.domain.port;

import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Output Port para persistencia de abrigos de emergencia.
 */
public interface AbrigoRepositoryPort {

    void salvar(Abrigo abrigo);

    Optional<Abrigo> buscarPorId(UUID id);

    List<Abrigo> listarTodos();
}
