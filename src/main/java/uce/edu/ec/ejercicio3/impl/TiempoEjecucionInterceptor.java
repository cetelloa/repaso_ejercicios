package uce.edu.ec.ejercicio3.impl;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.ejercicio3.anotation.MedirTiempo;

@MedirTiempo
@Interceptor
@Priority(1)
public class TiempoEjecucionInterceptor {

    @AroundInvoke
    public Object medirEjecucion(InvocationContext context) throws Exception {

        System.out.println("Se empieza medir el tiempo de Ejecucion....");

        long tIni = System.currentTimeMillis();

        Object result = context.proceed();

        long tFin = System.currentTimeMillis();

        System.out.println("El tiempo de ejecucion fue: " + (tFin - tIni) + " ms");

        return result;

    }

}
