package uce.edu.ec.ejercicio2.impl;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.ejercicio2.inter.Notificador;

@ApplicationScoped
public class NotificadorEmail implements Notificador {

    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println("Enviando correo a la bandeja: " + mensaje);
    }

}
