package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.notification;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.port.NotificadorEmergenciaPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ConsoleNotificadorEmergenciaAdapter implements NotificadorEmergenciaPort {

    private static final Logger log = LoggerFactory.getLogger(ConsoleNotificadorEmergenciaAdapter.class);

    @Override
    public void notificarAlerta(Alerta alerta, String mensagem) {
        log.info("[ALERTA-ABRIGO] ID={} | TIPO={} | GRAVIDADE={} | REGIAO={} | MSG={}",
                alerta.getId(), alerta.getTipo(), alerta.getGravidade(), alerta.getRegiao(), mensagem);
    }
}
