package com.ericajavaproagent.alertaabrigo.application;

import com.ericajavaproagent.alertaabrigo.application.usecase.AlocarVagasAbrigoUseCase;
import com.ericajavaproagent.alertaabrigo.domain.exception.RecursoNaoEncontradoException;
import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import com.ericajavaproagent.alertaabrigo.domain.port.AbrigoRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class AlocarVagasAbrigoUseCaseTest {

    @Mock
    private AbrigoRepositoryPort abrigoRepository;

    @InjectMocks
    private AlocarVagasAbrigoUseCase useCase;

    @Test
    @DisplayName("Deve ocupar vagas e salvar estado atualizado do abrigo")
    void deveOcuparVagasComSucesso() {
        // Arrange
        Abrigo abrigo = Abrigo.cadastrar("Ginasio Municipal", "Av. A, 1", "Zona Sul", 100);
        given(abrigoRepository.buscarPorId(abrigo.getId())).willReturn(Optional.of(abrigo));

        // Act
        Abrigo atualizado = useCase.ocuparVagas(abrigo.getId(), 25);

        // Assert
        assertThat(atualizado.getVagasOcupadas()).isEqualTo(25);
        assertThat(atualizado.vagasDisponiveis()).isEqualTo(75);
        then(abrigoRepository).should().salvar(abrigo);
    }

    @Test
    @DisplayName("Deve lancar RecursoNaoEncontradoException quando abrigo nao existir")
    void deveFalharQuandoAbrigoInexistente() {
        UUID idInexistente = UUID.randomUUID();
        given(abrigoRepository.buscarPorId(idInexistente)).willReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.ocuparVagas(idInexistente, 10))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessageContaining(idInexistente.toString());
    }
}
