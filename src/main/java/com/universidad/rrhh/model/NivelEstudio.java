package com.universidad.rrhh.model;

/**
 * Clase modelo para Nivel de Estudio
 */
public class NivelEstudio {
    private int idNivelEstudio;
    private String nombre;
    private boolean activo;
    
    public NivelEstudio() {}
    
    public NivelEstudio(int idNivelEstudio, String nombre) {
        this.idNivelEstudio = idNivelEstudio;
        this.nombre = nombre;
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdNivelEstudio() { return idNivelEstudio; }
    public void setIdNivelEstudio(int idNivelEstudio) { 
        this.idNivelEstudio = idNivelEstudio; 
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