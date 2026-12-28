package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.StatusAlerta;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;

import java.util.UUID;

public record AlertaResponseDTO(
        UUID id,
        TipoAlerta tipo,
        NivelGravidade gravidade,
        String regiao,
        String descricao,
        String status,
        String detalheStatus
) {
    public static AlertaResponseDTO fromDomain(Alerta alerta) {
        String statusNome = alerta.getStatus().getClass().getSimpleName();
        String detalhe = switch (alerta.getStatus()) {
            case StatusAlerta.Ativo a -> "Emitido em: " + a.emitidoEm();
            case StatusAlerta.EmAtendimento e -> "Equipe: " + e.equipeResponsavel() + " | Inicio: " + e.iniciadoEm();
            case StatusAlerta.Encerrado en -> "Encerrado em: " + en.encerradoEm() + " | Resolucao: " + en.resolucao();
        };

        return new AlertaResponseDTO(
                alerta.getId(),
                alerta.getTipo(),
                alerta.getGravidade(),
                alerta.getRegiao(),
                alerta.getDescricao(),
                statusNome,
                detalhe
        );
    }
}
