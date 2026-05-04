package uce.edu.ec.ejercicio3.impl;

import java.util.Random;

import jakarta.enterprise.context.Dependent;

@Dependent
public class GenerarCodigo {

    Random rand = new Random();

    public String generarQr() {

        int rest = rand.nextInt(500);
        return "ORD-" + rest;
    }

}
