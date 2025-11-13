package com.universidad.rrhh.exception;

/**
 * Excepción para registros duplicados
 */
public class DuplicateException extends RRHHException {
    
    private String campo;
    private Object valor;
    
    public DuplicateException(String campo, Object valor) {
        super("Ya existe un registro con " + campo + ": " + valor);
        this.campo = campo;
        this.valor = valor;
    }
    
    public String getCampo() {
        return campo;
    }
    
    public Object getValor() {
        return valor;
    }
}