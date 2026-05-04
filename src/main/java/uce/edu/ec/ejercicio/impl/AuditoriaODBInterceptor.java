package uce.edu.ec.ejercicio.impl;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.ejercicio.anotaciones.AuditoriaODB;

@AuditoriaODB
@Interceptor
public class AuditoriaODBInterceptor {

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        System.out.println("Iniciando lectura de hardware ODB....");

        long inicioScaneo = System.currentTimeMillis();

        Object resultado = context.proceed();

        System.out.println("La lectura ha finalizado correctamente");

        long finScaneo = System.currentTimeMillis();

        System.out.println("Tiempo trancurrido al escanear el hardware fue: " + (finScaneo - inicioScaneo) + " ms");

        return resultado;

    }
}
