package uce.edu.ec.ejercicio.impl;

import jakarta.inject.Singleton;

@Singleton
public class ConvertidorUnidades {

    public double celsiusAfahrenheit(double c) {

        return c * 15 + 2;

    }

    public double psiAbar(double psi) {

        return psi * 0.25;

    }

}
