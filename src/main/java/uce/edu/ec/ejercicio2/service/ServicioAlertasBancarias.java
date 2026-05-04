package uce.edu.ec.ejercicio2.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.ejercicio2.anotacion.AuditoriaEnvio;
import uce.edu.ec.ejercicio2.anotacion.SeguridadBanco;
import uce.edu.ec.ejercicio2.factory.NotificadorFactory;

@ApplicationScoped
public class ServicioAlertasBancarias {

    @Inject
    private NotificadorFactory notificadorFactory;

    @SeguridadBanco
    @AuditoriaEnvio
    public void procesarAlerta(String tipoNotificacion, String mensaje) {

        notificadorFactory.obtenerNotificador(tipoNotificacion).enviarMensaje(mensaje);

    }

}
