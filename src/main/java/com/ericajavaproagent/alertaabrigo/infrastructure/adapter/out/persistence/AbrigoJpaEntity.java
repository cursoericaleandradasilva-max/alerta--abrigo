package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "abrigos")
public class AbrigoJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 160)
    private String nome;

    @Column(nullable = false, length = 250)
    private String endereco;

    @Column(nullable = false, length = 120)
    private String regiao;

    @Column(nullable = false)
    private int capacidadeTotal;

    @Column(nullable = false)
    private int vagasOcupadas;

    @Column(nullable = false)
    private boolean aberto;

    public AbrigoJpaEntity() {
    }

    public AbrigoJpaEntity(UUID id, String nome, String endereco, String regiao,
                           int capacidadeTotal, int vagasOcupadas, boolean aberto) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.regiao = regiao;
        this.capacidadeTotal = capacidadeTotal;
        this.vagasOcupadas = vagasOcupadas;
        this.aberto = aberto;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getRegiao() {
        return regiao;
    }

    public int getCapacidadeTotal() {
        return capacidadeTotal;
    }

    public int getVagasOcupadas() {
        return vagasOcupadas;
    }

    public boolean isAberto() {
        return aberto;
    }
}
