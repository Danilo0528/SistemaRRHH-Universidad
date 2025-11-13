package com.universidad.rrhh.exception;

/**
 * Excepción para validación de datos
 */
public class ValidationException extends RRHHException {
    
    private String campo;
    
    public ValidationException(String mensaje) {
        super(mensaje);
    }
    
    public ValidationException(String campo, String mensaje) {
        super(mensaje);
        this.campo = campo;
    }
    
    public String getCampo() {
        return campo;
    }
    
    @Override
    public String getMessage() {
        if (campo != null) {
            return "Error en el campo '" + campo + "': " + super.getMessage();
        }
        return super.getMessage();
    }
}