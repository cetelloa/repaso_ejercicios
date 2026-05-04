package uce.edu.ec.ejercicio3.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import uce.edu.ec.ejercicio3.inter.Notificador;

@Named("email")
@ApplicationScoped
public class NotificadorEmail implements Notificador {

    @Override
    public void notificar(String mensaje) {

        System.out.println("El mensaje se enviara por correo: " + mensaje);

    }

}
