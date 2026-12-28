package com.ericajavaproagent.alertaabrigo.application.usecase;

import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import com.ericajavaproagent.alertaabrigo.domain.port.AbrigoRepositoryPort;

/**
 * Caso de Uso: Cadastrar abrigo de emergencia.
 */
public class CadastrarAbrigoUseCase {

    private final AbrigoRepositoryPort abrigoRepository;

    public CadastrarAbrigoUseCase(AbrigoRepositoryPort abrigoRepository) {
        this.abrigoRepository = abrigoRepository;
    }

    public Abrigo executar(String nome, String endereco, String regiao, int capacidadeTotal) {
        Abrigo abrigo = Abrigo.cadastrar(nome, endereco, regiao, capacidadeTotal);
        abrigoRepository.salvar(abrigo);
        return abrigo;
    }
}
