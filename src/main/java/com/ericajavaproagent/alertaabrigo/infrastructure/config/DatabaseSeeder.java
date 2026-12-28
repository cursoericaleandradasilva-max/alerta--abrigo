package com.ericajavaproagent.alertaabrigo.infrastructure.config;

import com.ericajavaproagent.alertaabrigo.application.usecase.CadastrarAbrigoUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.ConsultarAbrigosUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.ConsultarAlertasUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.EmitirAlertaUseCase;
import com.ericajavaproagent.alertaabrigo.domain.model.NivelGravidade;
import com.ericajavaproagent.alertaabrigo.domain.model.TipoAlerta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseSeeder.class);

    private final EmitirAlertaUseCase emitirAlertaUseCase;
    private final ConsultarAlertasUseCase consultarAlertasUseCase;
    private final CadastrarAbrigoUseCase cadastrarAbrigoUseCase;
    private final ConsultarAbrigosUseCase consultarAbrigosUseCase;

    public DatabaseSeeder(EmitirAlertaUseCase emitirAlertaUseCase,
                          ConsultarAlertasUseCase consultarAlertasUseCase,
                          CadastrarAbrigoUseCase cadastrarAbrigoUseCase,
                          ConsultarAbrigosUseCase consultarAbrigosUseCase) {
        this.emitirAlertaUseCase = emitirAlertaUseCase;
        this.consultarAlertasUseCase = consultarAlertasUseCase;
        this.cadastrarAbrigoUseCase = cadastrarAbrigoUseCase;
        this.consultarAbrigosUseCase = consultarAbrigosUseCase;
    }

    @Override
    public void run(String... args) {
        if (consultarAlertasUseCase.listarTodos().isEmpty()) {
            emitirAlertaUseCase.executar(
                    TipoAlerta.ENCHENTE,
                    NivelGravidade.CRITICA,
                    "Zona Sul",
                    "Elevacao rapida do nivel do rio com risco de alagamento em vias principais."
            );
            emitirAlertaUseCase.executar(
                    TipoAlerta.VENDAVAL,
                    NivelGravidade.ALTA,
                    "Zona Norte",
                    "Rajadas intensas com risco de queda de arvores e interrupcao de energia."
            );
            log.info("Banco populado com 2 alertas iniciais.");
        }

        if (consultarAbrigosUseCase.listarTodos().isEmpty()) {
            cadastrarAbrigoUseCase.executar(
                    "Ginasio Municipal Esperanca",
                    "Av. Central, 400",
                    "Zona Sul",
                    150
            );
            cadastrarAbrigoUseCase.executar(
                    "Escola Estadual Horizonte",
                    "Rua das Palmeiras, 120",
                    "Zona Norte",
                    80
            );
            log.info("Banco populado com 2 abrigos iniciais.");
        }
    }
}
