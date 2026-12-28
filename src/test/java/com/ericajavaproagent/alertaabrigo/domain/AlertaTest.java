package com.ericajavaproagent.alertaabrigo.domain;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.StatusAlerta;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AlertaTest {

    @Test
    @DisplayName("Deve emitir alerta sempre no estado inicial Ativo")
    void deveEmitirAlertaNoEstadoAtivo() {
        Alerta alerta = Alerta.emitir(TipoAlerta.ENCHENTE, NivelGravidade.CRITICA, "Zona Sul", "Alagamento severo");

        assertThat(alerta.getId()).isNotNull();
        assertThat(alerta.getStatus()).isInstanceOf(StatusAlerta.Ativo.class);
    }

    @Test
    @DisplayName("Deve permitir transicao de Ativo para EmAtendimento e depois Encerrado")
    void devePermitirCicloCompletoDeAtendimento() {
        Alerta alerta = Alerta.emitir(TipoAlerta.DESLIZAMENTO, NivelGravidade.ALTA, "Zona Leste", "Encosta instavel");

        alerta.transicionarPara(new StatusAlerta.EmAtendimento(LocalDateTime.now(), "Defesa Civil"));
        assertThat(alerta.getStatus()).isInstanceOf(StatusAlerta.EmAtendimento.class);

        alerta.transicionarPara(new StatusAlerta.Encerrado(LocalDateTime.now(), "Area evacuada e estabilizada"));
        assertThat(alerta.getStatus()).isInstanceOf(StatusAlerta.Encerrado.class);
    }

    @Test
    @DisplayName("Nao deve permitir alterar um alerta ja encerrado")
    void naoDevePermitirTransicaoAposEncerramento() {
        Alerta alerta = Alerta.emitir(TipoAlerta.VENDAVAL, NivelGravidade.MODERADA, "Centro", "Ventos fortes");
        alerta.transicionarPara(new StatusAlerta.Encerrado(LocalDateTime.now(), "Normalizado"));

        assertThatThrownBy(() ->
                alerta.transicionarPara(new StatusAlerta.EmAtendimento(LocalDateTime.now(), "Equipe A")))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Transicao de status invalida");
    }
}
