package com.universidad.rrhh.exception;

/**
 * Excepción cuando no se encuentra un registro
 */
public class NotFoundException extends RRHHException {
    
    public NotFoundException(String entidad, Object id) {
        super("No se encontró " + entidad + " con ID: " + id);
    }
    
    public NotFoundException(String mensaje) {
        super(mensaje);
    }
}
