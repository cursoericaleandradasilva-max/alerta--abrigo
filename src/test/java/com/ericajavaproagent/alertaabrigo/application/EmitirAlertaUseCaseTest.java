package com.ericajavaproagent.alertaabrigo.application;

import com.ericajavaproagent.alertaabrigo.application.usecase.EmitirAlertaUseCase;
import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;
import com.ericajavaproagent.alertaabrigo.domain.port.AlertaRepositoryPort;
import com.ericajavaproagent.alertaabrigo.domain.port.NotificadorEmergenciaPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class EmitirAlertaUseCaseTest {

    @Mock
    private AlertaRepositoryPort alertaRepository;

    @Mock
    private NotificadorEmergenciaPort notificador;

    @InjectMocks
    private EmitirAlertaUseCase useCase;

    @Test
    @DisplayName("Deve persistir o alerta emitido e disparar notificacao de emergencia")
    void deveEmitirENotificarAlerta() {
        // Act
        Alerta alerta = useCase.executar(
                TipoAlerta.INCENDIO, NivelGravidade.CRITICA, "Zona Leste", "Foco proximo a area residencial");

        // Assert
        assertThat(alerta.getId()).isNotNull();
        assertThat(alerta.getTipo()).isEqualTo(TipoAlerta.INCENDIO);
        then(alertaRepository).should().salvar(alerta);
        then(notificador).should().notificarAlerta(any(Alerta.class), anyString());
    }
}
