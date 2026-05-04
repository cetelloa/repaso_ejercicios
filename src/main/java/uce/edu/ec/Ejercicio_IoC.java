package uce.edu.ec;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;
import uce.edu.ec.ejercicio.impl.ServicioDiagnosticoVehiculo;
import uce.edu.ec.ejercicio.model.DatosODB;
import uce.edu.ec.ejercicio2.service.ServicioAlertasBancarias;
import uce.edu.ec.ejercicio3.impl.GestorOrdenes;

public class Ejercicio_IoC {

    public static void main(String[] args) {

        Quarkus.run(App.class, args);

    }

    public static class App implements QuarkusApplication {

        @Inject
        private ServicioDiagnosticoVehiculo servicioDiagnosticoVehiculo;

        @Inject
        private ServicioAlertasBancarias servicioAlertasBancarias;

        @Inject
        private GestorOrdenes gestorOrdenes;

        @Override
        public int run(String... args) {

            DatosODB v1 = new DatosODB(80, 55.48);
            servicioDiagnosticoVehiculo.evaluar(v1);
            System.out.println("--------------------------------------------------------------");

            this.servicioAlertasBancarias.procesarAlerta("SMS", "Intento login fallido");
            System.out.println("--------------------------------------------------------------");
            servicioAlertasBancarias.procesarAlerta("EMAIL", "Cambio de password exitoso");

            System.out.println("-------------------------------------------");
            gestorOrdenes.procesarOrden("Reparar motor");
            System.out.println("-------------------------------------------");
            gestorOrdenes.procesarOrden("Realizando tarea");

            return 0;

        }
    }

}
