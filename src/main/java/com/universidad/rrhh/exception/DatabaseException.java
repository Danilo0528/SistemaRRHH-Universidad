package com.universidad.rrhh.exception;

/**
 * Excepción para errores relacionados con la base de datos
 */
public class DatabaseException extends RRHHException {
    
    public DatabaseException(String mensaje) {
        super(mensaje);
    }
    
    public DatabaseException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}