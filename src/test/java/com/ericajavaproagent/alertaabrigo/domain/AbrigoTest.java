package com.ericajavaproagent.alertaabrigo.domain;

import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AbrigoTest {

    @Test
    @DisplayName("Deve cadastrar abrigo aberto com vagas totalmente disponiveis")
    void deveCadastrarAbrigoAberto() {
        Abrigo abrigo = Abrigo.cadastrar("Ginasio Central", "Av. Brasil, 100", "Centro", 100);

        assertThat(abrigo.isAberto()).isTrue();
        assertThat(abrigo.vagasDisponiveis()).isEqualTo(100);
    }

    @Test
    @DisplayName("Deve ocupar e liberar vagas respeitando a capacidade")
    void deveOcuparELiberarVagas() {
        Abrigo abrigo = Abrigo.cadastrar("Escola Municipal", "Rua A, 10", "Zona Sul", 50);

        abrigo.ocuparVagas(20);
        assertThat(abrigo.vagasDisponiveis()).isEqualTo(30);

        abrigo.liberarVagas(5);
        assertThat(abrigo.vagasDisponiveis()).isEqualTo(35);
    }

    @Test
    @DisplayName("Nao deve permitir ocupar acima da capacidade total")
    void naoDeveExcederCapacidade() {
        Abrigo abrigo = Abrigo.cadastrar("Quadra Coberta", "Rua B, 20", "Zona Norte", 10);

        assertThatThrownBy(() -> abrigo.ocuparVagas(11))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Capacidade insuficiente");
    }

    @Test
    @DisplayName("Nao deve permitir ocupar vagas quando abrigo estiver fechado")
    void naoDeveOcuparAbrigoFechado() {
        Abrigo abrigo = Abrigo.cadastrar("Salao Comunitario", "Rua C, 30", "Zona Oeste", 40);
        abrigo.fechar();

        assertThatThrownBy(() -> abrigo.ocuparVagas(5))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Abrigo fechado");
    }
}
