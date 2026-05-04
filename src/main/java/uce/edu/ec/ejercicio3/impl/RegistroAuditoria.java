package uce.edu.ec.ejercicio3.impl;

import java.util.ArrayList;
import java.util.List;

import jakarta.inject.Singleton;

@Singleton
public class RegistroAuditoria {

    private List<String> logs = new ArrayList<>();

    public void agregarLog(String log) {

        logs.add(log);

    }

}
