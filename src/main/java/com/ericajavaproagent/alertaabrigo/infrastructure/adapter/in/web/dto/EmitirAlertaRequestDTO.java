package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto;

import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmitirAlertaRequestDTO(
        @NotNull(message = "O tipo de alerta e obrigatorio")
        TipoAlerta tipo,

        @NotNull(message = "O nivel de gravidade e obrigatorio")
        NivelGravidade gravidade,

        @NotBlank(message = "A regiao e obrigatoria")
        String regiao,

        @NotBlank(message = "A descricao e obrigatoria")
        String descricao
) {}
