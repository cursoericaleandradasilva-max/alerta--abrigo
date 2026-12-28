package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "alertas")
public class AlertaJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 40)
    private String tipo;

    @Column(nullable = false, length = 20)
    private String gravidade;

    @Column(nullable = false, length = 120)
    private String regiao;

    @Column(nullable = false, length = 600)
    private String descricao;

    @Column(nullable = false, length = 30)
    private String statusTipo;

    @Column(nullable = false)
    private LocalDateTime statusData;

    @Column(length = 400)
    private String statusDetalhe;

    public AlertaJpaEntity() {
    }

    public AlertaJpaEntity(UUID id, String tipo, String gravidade, String regiao, String descricao,
                           String statusTipo, LocalDateTime statusData, String statusDetalhe) {
        this.id = id;
        this.tipo = tipo;
        this.gravidade = gravidade;
        this.regiao = regiao;
        this.descricao = descricao;
        this.statusTipo = statusTipo;
        this.statusData = statusData;
        this.statusDetalhe = statusDetalhe;
    }

    public UUID getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public String getGravidade() {
        return gravidade;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getStatusTipo() {
        return statusTipo;
    }

    public LocalDateTime getStatusData() {
        return statusData;
    }

    public String getStatusDetalhe() {
        return statusDetalhe;
    }
}
