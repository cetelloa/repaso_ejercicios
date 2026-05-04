package uce.edu.ec.ejercicio2.impl;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.ejercicio2.anotacion.SeguridadBanco;

@SeguridadBanco
@Interceptor
@Priority(1)
public class SeguridadBancoInterceptor {

    @AroundInvoke
    public Object verificarSeguridad(InvocationContext context) throws Exception {

        System.out.println("Verificando permisos del sistema..... ");

        Object resultado = context.proceed();

        return resultado;
    }

}
