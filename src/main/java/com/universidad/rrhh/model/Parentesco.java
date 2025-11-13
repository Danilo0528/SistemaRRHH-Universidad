package com.universidad.rrhh.model;

/**
 * Clase modelo para Parentesco
 */
public class Parentesco {
    private int idParentesco;
    private String nombre;
    private boolean activo;
    
    public Parentesco() {}
    
    public Parentesco(int idParentesco, String nombre) {
        this.idParentesco = idParentesco;
        this.nombre = nombre;
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdParentesco() { return idParentesco; }
    public void setIdParentesco(int idParentesco) { 
        this.idParentesco = idParentesco; 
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