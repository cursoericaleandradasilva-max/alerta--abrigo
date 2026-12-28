package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto;

import com.ericajavaproagent.alertaabrigo.domain.model.StatusAlerta;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record AtualizarStatusAlertaRequestDTO(
        @NotBlank(message = "O novo status e obrigatorio (EM_ATENDIMENTO ou ENCERRADO)")
        String novoStatusTipo,

        String detalhe
) {
    public StatusAlerta toDomainStatus() {
        String tipoNormalizado = novoStatusTipo != null ? novoStatusTipo.trim().toUpperCase() : "";
        LocalDateTime agora = LocalDateTime.now();

        return switch (tipoNormalizado) {
            case "EM_ATENDIMENTO" -> new StatusAlerta.EmAtendimento(
                    agora,
                    detalhe != null && !detalhe.isBlank() ? detalhe.trim() : "Defesa Civil"
            );
            case "ENCERRADO" -> new StatusAlerta.Encerrado(
                    agora,
                    detalhe != null && !detalhe.isBlank() ? detalhe.trim() : "Situacao normalizada"
            );
            default -> throw new IllegalStateException(
                    "Status de alerta invalido: '" + novoStatusTipo + "'. Use EM_ATENDIMENTO ou ENCERRADO.");
        };
    }
}
