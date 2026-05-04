package uce.edu.ec.ejercicio.impl;

import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.ejercicio.anotaciones.AuditoriaODB;
import uce.edu.ec.ejercicio.inter.LectorSensorODB;
import uce.edu.ec.ejercicio.model.DatosODB;

@ApplicationScoped
public class LectorPresionAceite implements LectorSensorODB {

    @AuditoriaODB
    @Override
    public double obtenerLectura(DatosODB datosODB) {
        return datosODB.getPresionAceite();
    }

}
