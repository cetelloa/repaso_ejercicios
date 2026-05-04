package uce.edu.ec.ejercicio2.impl;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.ejercicio2.inter.Notificador;

@ApplicationScoped
public class NotificadorSMS implements Notificador {

    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println("Enviando SMS al celular: " + mensaje);
    }

}
