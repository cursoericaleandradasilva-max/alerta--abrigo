package com.ericajavaproagent.alertaabrigo.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Entidade Rica (Aggregate Root): Alerta de Emergencia.
 * Protege as regras invariantes de criacao e transicao de estados (State Pattern).
 */
public final class Alerta {

    private final UUID id;
    private final TipoAlerta tipo;
    private final NivelGravidade gravidade;
    private final String regiao;
    private final String descricao;
    private StatusAlerta status;

    public Alerta(UUID id, TipoAlerta tipo, NivelGravidade gravidade,
                  String regiao, String descricao, StatusAlerta status) {
        this.id = Objects.requireNonNull(id, "id e obrigatorio");
        this.tipo = Objects.requireNonNull(tipo, "tipo de alerta e obrigatorio");
        this.gravidade = Objects.requireNonNull(gravidade, "nivel de gravidade e obrigatorio");
        this.regiao = exigirTexto(regiao, "regiao e obrigatoria");
        this.descricao = exigirTexto(descricao, "descricao e obrigatoria");
        this.status = Objects.requireNonNull(status, "status e obrigatorio");
    }

    /**
     * Factory Method: todo alerta nasce no estado inicial Ativo.
     */
    public static Alerta emitir(TipoAlerta tipo, NivelGravidade gravidade, String regiao, String descricao) {
        return new Alerta(
                UUID.randomUUID(),
                tipo,
                gravidade,
                regiao,
                descricao,
                new StatusAlerta.Ativo(LocalDateTime.now())
        );
    }

    /**
     * Valida e executa a transicao na maquina de estados.
     */
    public void transicionarPara(StatusAlerta novoStatus) {
        Objects.requireNonNull(novoStatus, "novo status e obrigatorio");
        boolean valido = switch (this.status) {
            case StatusAlerta.Ativo a -> novoStatus instanceof StatusAlerta.EmAtendimento
                    || novoStatus instanceof StatusAlerta.Encerrado;
            case StatusAlerta.EmAtendimento e -> novoStatus instanceof StatusAlerta.Encerrado;
            case StatusAlerta.Encerrado en -> false;
        };

        if (!valido) {
            throw new IllegalStateException(
                    "Transicao de status invalida para alerta: %s -> %s".formatted(
                            this.status.getClass().getSimpleName(),
                            novoStatus.getClass().getSimpleName()
                    ));
        }
        this.status = novoStatus;
    }

    private static String exigirTexto(String valor, String mensagem) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor.trim();
    }

    public UUID getId() {
        return id;
    }

    public TipoAlerta getTipo() {
        return tipo;
    }

    public NivelGravidade getGravidade() {
        return gravidade;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusAlerta getStatus() {
        return status;
    }
}
