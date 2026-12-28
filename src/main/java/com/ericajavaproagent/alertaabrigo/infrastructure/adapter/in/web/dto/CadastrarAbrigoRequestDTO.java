package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CadastrarAbrigoRequestDTO(
        @NotBlank(message = "O nome do abrigo e obrigatorio")
        String nome,

        @NotBlank(message = "O endereco e obrigatorio")
        String endereco,

        @NotBlank(message = "A regiao e obrigatoria")
        String regiao,

        @Positive(message = "A capacidade total deve ser maior que zero")
        int capacidadeTotal
) {}
