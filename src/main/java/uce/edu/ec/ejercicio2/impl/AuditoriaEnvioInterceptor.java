package uce.edu.ec.ejercicio2.impl;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.ejercicio2.anotacion.AuditoriaEnvio;

@AuditoriaEnvio
@Interceptor
@Priority(2)
public class AuditoriaEnvioInterceptor {

    @AroundInvoke
    public Object verificarEnvio(InvocationContext context) throws Exception {

        System.out.println("Registrando en la base de datos el intento de envio....");

        Object resultado = context.proceed();

        return resultado;

    }

}
