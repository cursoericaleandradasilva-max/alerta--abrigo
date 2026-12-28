package com.ericajavaproagent.alertaabrigo.infrastructure.config;

import com.ericajavaproagent.alertaabrigo.application.usecase.AlocarVagasAbrigoUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.AtualizarStatusAlertaUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.CadastrarAbrigoUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.ConsultarAbrigosUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.ConsultarAlertasUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.EmitirAlertaUseCase;
import com.ericajavaproagent.alertaabrigo.domain.port.AbrigoRepositoryPort;
import com.ericajavaproagent.alertaabrigo.domain.port.AlertaRepositoryPort;
import com.ericajavaproagent.alertaabrigo.domain.port.NotificadorEmergenciaPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Conecta os casos de uso puros da camada application aos adaptadores da infraestrutura.
 */
@Configuration
public class DomainConfig {

    @Bean
    public EmitirAlertaUseCase emitirAlertaUseCase(AlertaRepositoryPort alertaRepository,
                                                   NotificadorEmergenciaPort notificador) {
        return new EmitirAlertaUseCase(alertaRepository, notificador);
    }

    @Bean
    public AtualizarStatusAlertaUseCase atualizarStatusAlertaUseCase(AlertaRepositoryPort alertaRepository,
                                                                     NotificadorEmergenciaPort notificador) {
        return new AtualizarStatusAlertaUseCase(alertaRepository, notificador);
    }

    @Bean
    public ConsultarAlertasUseCase consultarAlertasUseCase(AlertaRepositoryPort alertaRepository) {
        return new ConsultarAlertasUseCase(alertaRepository);
    }

    @Bean
    public CadastrarAbrigoUseCase cadastrarAbrigoUseCase(AbrigoRepositoryPort abrigoRepository) {
        return new CadastrarAbrigoUseCase(abrigoRepository);
    }

    @Bean
    public AlocarVagasAbrigoUseCase alocarVagasAbrigoUseCase(AbrigoRepositoryPort abrigoRepository) {
        return new AlocarVagasAbrigoUseCase(abrigoRepository);
    }

    @Bean
    public ConsultarAbrigosUseCase consultarAbrigosUseCase(AbrigoRepositoryPort abrigoRepository) {
        return new ConsultarAbrigosUseCase(abrigoRepository);
    }
}
