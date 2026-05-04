package uce.edu.ec.ejercicio3.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import uce.edu.ec.ejercicio3.inter.Notificador;

@Named("sms")
@ApplicationScoped
public class NotificadorSMS implements Notificador {

    @Override
    public void notificar(String mensaje) {

        System.out.println("El mensaje se enviara por SMS: " + mensaje);

    }

}
