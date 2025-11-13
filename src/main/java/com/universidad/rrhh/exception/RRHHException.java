package com.universidad.rrhh.exception;

/**
 * Excepción base para el sistema de RRHH
 */
public class RRHHException extends Exception {
    
    public RRHHException(String mensaje) {
        super(mensaje);
    }
    
    public RRHHException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}