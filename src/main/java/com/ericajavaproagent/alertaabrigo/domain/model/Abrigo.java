package com.ericajavaproagent.alertaabrigo.domain.model;

import java.util.Objects;
import java.util.UUID;

/**
 * Entidade Rica (Aggregate Root): Abrigo de Emergencia.
 * Encapsula invariantes de capacidade, ocupacao e disponibilidade.
 */
public final class Abrigo {

    private final UUID id;
    private final String nome;
    private final String endereco;
    private final String regiao;
    private final int capacidadeTotal;
    private int vagasOcupadas;
    private boolean aberto;

    public Abrigo(UUID id, String nome, String endereco, String regiao,
                  int capacidadeTotal, int vagasOcupadas, boolean aberto) {
        this.id = Objects.requireNonNull(id, "id e obrigatorio");
        this.nome = exigirTexto(nome, "nome do abrigo e obrigatorio");
        this.endereco = exigirTexto(endereco, "endereco do abrigo e obrigatorio");
        this.regiao = exigirTexto(regiao, "regiao do abrigo e obrigatoria");
        if (capacidadeTotal <= 0) {
            throw new IllegalArgumentException("capacidade total deve ser maior que zero");
        }
        if (vagasOcupadas < 0 || vagasOcupadas > capacidadeTotal) {
            throw new IllegalArgumentException("vagas ocupadas devem estar entre 0 e a capacidade total");
        }
        this.capacidadeTotal = capacidadeTotal;
        this.vagasOcupadas = vagasOcupadas;
        this.aberto = aberto;
    }

    /**
     * Factory Method: cria um novo abrigo aberto com zero ocupacao.
     */
    public static Abrigo cadastrar(String nome, String endereco, String regiao, int capacidadeTotal) {
        return new Abrigo(UUID.randomUUID(), nome, endereco, regiao, capacidadeTotal, 0, true);
    }

    public int vagasDisponiveis() {
        return capacidadeTotal - vagasOcupadas;
    }

    public boolean aceitaNovasPessoas(int quantidade) {
        return aberto && quantidade > 0 && vagasDisponiveis() >= quantidade;
    }

    public void ocuparVagas(int quantidade) {
        if (!aberto) {
            throw new IllegalStateException("Abrigo fechado para novas alocacoes.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade de vagas deve ser maior que zero");
        }
        if (vagasDisponiveis() < quantidade) {
            throw new IllegalStateException(
                    "Capacidade insuficiente no abrigo %s. Vagas disponiveis: %d".formatted(nome, vagasDisponiveis()));
        }
        this.vagasOcupadas += quantidade;
    }

    public void liberarVagas(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade de vagas deve ser maior que zero");
        }
        if (quantidade > vagasOcupadas) {
            throw new IllegalStateException("Nao e possivel liberar mais vagas do que as ocupadas.");
        }
        this.vagasOcupadas -= quantidade;
    }

    public void fechar() {
        this.aberto = false;
    }

    public void reabrir() {
        this.aberto = true;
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
