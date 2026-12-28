package com.ericajavaproagent.alertaabrigo.application.usecase;

import com.ericajavaproagent.alertaabrigo.domain.exception.RecursoNaoEncontradoException;
import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import com.ericajavaproagent.alertaabrigo.domain.port.AbrigoRepositoryPort;

import java.util.UUID;

/**
 * Caso de Uso: Ocupar ou liberar vagas em um abrigo de emergencia.
 */
public class AlocarVagasAbrigoUseCase {

    private final AbrigoRepositoryPort abrigoRepository;

    public AlocarVagasAbrigoUseCase(AbrigoRepositoryPort abrigoRepository) {
        this.abrigoRepository = abrigoRepository;
    }

    public Abrigo ocuparVagas(UUID abrigoId, int quantidade) {
        Abrigo abrigo = buscar(abrigoId);
        abrigo.ocuparVagas(quantidade);
        abrigoRepository.salvar(abrigo);
        return abrigo;
    }

    public Abrigo liberarVagas(UUID abrigoId, int quantidade) {
        Abrigo abrigo = buscar(abrigoId);
        abrigo.liberarVagas(quantidade);
        abrigoRepository.salvar(abrigo);
        return abrigo;
    }

    private Abrigo buscar(UUID abrigoId) {
        return abrigoRepository.buscarPorId(abrigoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Abrigo nao encontrado: " + abrigoId));
    }
}
