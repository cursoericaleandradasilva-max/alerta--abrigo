package com.ericajavaproagent.alertaabrigo.domain.model;

import java.time.LocalDateTime;

/**
 * State Pattern com Sealed Interface (Java 21).
 * Modela o ciclo de vida de um alerta de emergencia com imutabilidade e tipagem estrita.
 */
public sealed interface StatusAlerta
        permits StatusAlerta.Ativo,
                StatusAlerta.EmAtendimento,
                StatusAlerta.Encerrado {

    record Ativo(LocalDateTime emitidoEm) implements StatusAlerta {}

    record EmAtendimento(LocalDateTime iniciadoEm, String equipeResponsavel) implements StatusAlerta {}

    record Encerrado(LocalDateTime encerradoEm, String resolucao) implements StatusAlerta {}
}
