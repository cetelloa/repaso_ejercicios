package uce.edu.ec.ejercicio.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.ejercicio.anotaciones.AuditoriaODB;
import uce.edu.ec.ejercicio.model.DatosODB;

@ApplicationScoped
public class ServicioDiagnosticoVehiculo {

    // @Inject
    // private LectorPresionAceite lectorPresionAceite;
    // @Inject
    // private LecturaTemperatura lecturaTemperatura;
    // @Inject
    // private ConvertidorUnidades convertidorUnidades;

    // @Inject
    // public ServicioDiagnosticoVehiculo(LectorPresionAceite lectorPresionAceite,
    // LecturaTemperatura lecturaTemperatura,
    // ConvertidorUnidades convertidorUnidades) {

    // this.lectorPresionAceite = lectorPresionAceite;
    // this.lecturaTemperatura = lecturaTemperatura;
    // this.convertidorUnidades = convertidorUnidades;

    // }

    private LectorPresionAceite lectorPresionAceite;
    private LecturaTemperatura lecturaTemperatura;
    private ConvertidorUnidades convertidorUnidades;

    @Inject // <--- Aquí ocurre la magia
    public void inyeccionPorMetodo(LectorPresionAceite lectorPresionAceite,
            LecturaTemperatura lecturaTemperatura,
            ConvertidorUnidades convertidorUnidades) {

        this.lectorPresionAceite = lectorPresionAceite;
        this.lecturaTemperatura = lecturaTemperatura;
        this.convertidorUnidades = convertidorUnidades;
    }

    @AuditoriaODB
    public void evaluar(DatosODB datosODB) {

        double presionAceite = convertidorUnidades.psiAbar(lectorPresionAceite.obtenerLectura(datosODB));
        double temperaturaMotor = convertidorUnidades.celsiusAfahrenheit(lecturaTemperatura.obtenerLectura(datosODB));
        System.out.println("Evaluando Sistema");

        try {

            if (presionAceite < 60) {
                System.out.println("La presion de aceite es baja!!!!");

            } else {
                System.out.println("La presion es normal");
            }

            if (temperaturaMotor > 100) {
                System.out.println("El motor se ha recalentado!!!!!");

            } else {
                System.out.println("La temperatura es normal");
            }

            Thread.sleep(1000);

        } catch (Exception e) {

        }

    }

}
