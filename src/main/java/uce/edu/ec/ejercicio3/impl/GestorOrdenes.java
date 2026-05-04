package uce.edu.ec.ejercicio3.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import uce.edu.ec.ejercicio3.inter.Notificador;
import uce.edu.ec.ejercicio3.anotation.MedirTiempo;

@ApplicationScoped
public class GestorOrdenes {

    private RegistroAuditoria registroAuditoria;
    private GenerarCodigo generarCodigo;
    private Notificador notificador;

    @Inject
    public GestorOrdenes(RegistroAuditoria registroAuditoria,
            GenerarCodigo generarCodigo, @Named("email") Notificador notificador) {

        this.generarCodigo = generarCodigo;
        this.notificador = notificador;
        this.registroAuditoria = registroAuditoria;
    }

    @MedirTiempo
    public void procesarOrden(String descripcion) {

        System.out.println("La tarea esta siendo procesada....");
        System.out.println("Procesando la orden con el codigo: " + (generarCodigo.generarQr()));
        notificador.notificar("Completada");
        registroAuditoria.agregarLog(descripcion);
        System.out.println("La tarea con la descripcion: " + descripcion + " fue procesada");

    }

}
