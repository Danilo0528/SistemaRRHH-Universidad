package com.universidad.rrhh.model;
/**
 * Clase modelo para Estado Civil
 */
public class EstadoCivil {
    private int idEstadoCivil;
    private String nombre;
    private boolean activo;
    
    public EstadoCivil() {}
    
    public EstadoCivil(int idEstadoCivil, String nombre) {
        this.idEstadoCivil = idEstadoCivil;
        this.nombre = nombre;
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdEstadoCivil() { return idEstadoCivil; }
    public void setIdEstadoCivil(int idEstadoCivil) { 
        this.idEstadoCivil = idEstadoCivil; 
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    
    @Override
    public String toString() {
        return nombre;
    }
}
