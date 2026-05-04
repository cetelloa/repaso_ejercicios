package uce.edu.ec.ejercicio2.factory;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import uce.edu.ec.ejercicio2.impl.NotificadorEmail;
import uce.edu.ec.ejercicio2.impl.NotificadorSMS;
import uce.edu.ec.ejercicio2.inter.Notificador;

@Singleton
public class NotificadorFactory {

    @Inject
    private NotificadorEmail notificadorEmail;

    @Inject
    private NotificadorSMS notificadorSMS;

    public Notificador obtenerNotificador(String tipo) {

        if (tipo.equals("SMS")) {
            return notificadorSMS;
        } else if (tipo.equals("EMAIL")) {
            return notificadorEmail;
        } else {
            throw new IllegalArgumentException("No existe tipo de notificacion en este caso!!!");
        }

    }

}
