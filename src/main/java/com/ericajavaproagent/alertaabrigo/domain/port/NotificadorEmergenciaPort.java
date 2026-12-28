package com.ericajavaproagent.alertaabrigo.domain.port;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;

/**
 * Output Port para disparo de notificacoes de emergencia.
 */
public interface NotificadorEmergenciaPort {

    void notificarAlerta(Alerta alerta, String mensagem);
}
