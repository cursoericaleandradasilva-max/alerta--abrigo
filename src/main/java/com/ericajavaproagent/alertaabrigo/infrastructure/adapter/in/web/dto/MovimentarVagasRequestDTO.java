package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Positive;

public record MovimentarVagasRequestDTO(
        @Positive(message = "A quantidade de vagas deve ser maior que zero")
        int quantidade
) {}
