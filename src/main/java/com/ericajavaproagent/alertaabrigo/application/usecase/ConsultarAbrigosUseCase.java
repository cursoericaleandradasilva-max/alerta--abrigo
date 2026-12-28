package com.ericajavaproagent.alertaabrigo.application.usecase;

import com.ericajavaproagent.alertaabrigo.domain.exception.RecursoNaoEncontradoException;
import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import com.ericajavaproagent.alertaabrigo.domain.port.AbrigoRepositoryPort;

import java.util.List;
import java.util.UUID;

/**
 * Caso de Uso: Consultar abrigos de emergencia.
 */
public class ConsultarAbrigosUseCase {

    private final AbrigoRepositoryPort abrigoRepository;

    public ConsultarAbrigosUseCase(AbrigoRepositoryPort abrigoRepository) {
        this.abrigoRepository = abrigoRepository;
    }

    public Abrigo buscarPorId(UUID id) {
        return abrigoRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Abrigo nao encontrado: " + id));
    }

    public List<Abrigo> listarTodos() {
        return abrigoRepository.listarTodos();
    }

    public List<Abrigo> listarDisponiveisPorRegiao(String regiao, int vagasMinimas) {
        String filtro = regiao != null ? regiao.trim().toLowerCase() : "";
        return abrigoRepository.listarTodos().stream()
                .filter(a -> a.aceitaNovasPessoas(vagasMinimas))
                .filter(a -> filtro.isEmpty() || a.getRegiao().toLowerCase().contains(filtro))
                .toList();
    }
}
