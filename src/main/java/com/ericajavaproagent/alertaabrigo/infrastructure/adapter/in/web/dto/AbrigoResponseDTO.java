package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto;

import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;

import java.util.UUID;

public record AbrigoResponseDTO(
        UUID id,
        String nome,
        String endereco,
        String regiao,
        int capacidadeTotal,
        int vagasOcupadas,
        int vagasDisponiveis,
        boolean aberto
) {
    public static AbrigoResponseDTO fromDomain(Abrigo abrigo) {
        return new AbrigoResponseDTO(
                abrigo.getId(),
                abrigo.getNome(),
                abrigo.getEndereco(),
                abrigo.getRegiao(),
                abrigo.getCapacidadeTotal(),
                abrigo.getVagasOcupadas(),
                abrigo.vagasDisponiveis(),
                abrigo.isAberto()
        );
    }
}
