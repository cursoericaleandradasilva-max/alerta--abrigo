package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.StatusAlerta;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AlertaMapper {

    public AlertaJpaEntity toJpa(Alerta domain) {
        String tipo;
        LocalDateTime data;
        String detalhe = null;

        switch (domain.getStatus()) {
            case StatusAlerta.Ativo a -> {
                tipo = "ATIVO";
                data = a.emitidoEm();
            }
            case StatusAlerta.EmAtendimento e -> {
                tipo = "EM_ATENDIMENTO";
                data = e.iniciadoEm();
                detalhe = e.equipeResponsavel();
            }
            case StatusAlerta.Encerrado en -> {
                tipo = "ENCERRADO";
                data = en.encerradoEm();
                detalhe = en.resolucao();
            }
        }

        return new AlertaJpaEntity(
                domain.getId(),
                domain.getTipo().name(),
                domain.getGravidade().name(),
                domain.getRegiao(),
                domain.getDescricao(),
                tipo,
                data,
                detalhe
        );
    }

    public Alerta toDomain(AlertaJpaEntity entity) {
        StatusAlerta status = switch (entity.getStatusTipo()) {
            case "EM_ATENDIMENTO" -> new StatusAlerta.EmAtendimento(entity.getStatusData(),
                    entity.getStatusDetalhe() != null ? entity.getStatusDetalhe() : "Defesa Civil");
            case "ENCERRADO" -> new StatusAlerta.Encerrado(entity.getStatusData(),
                    entity.getStatusDetalhe() != null ? entity.getStatusDetalhe() : "Ocorrencia encerrada");
            default -> new StatusAlerta.Ativo(entity.getStatusData());
        };

        return new Alerta(
                entity.getId(),
                TipoAlerta.valueOf(entity.getTipo()),
                NivelGravidade.valueOf(entity.getGravidade()),
                entity.getRegiao(),
                entity.getDescricao(),
                status
        );
    }
}
