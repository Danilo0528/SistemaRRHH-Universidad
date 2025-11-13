
package com.universidad.rrhh.model;

import java.time.LocalDate;

/**
 * Clase modelo para Tipo de Identificación
 */
public class TipoIdentificacion {
    private int idTipoIdentificacion;
    private String nombre;
    private String sigla;
    private boolean activo;
    
    public TipoIdentificacion() {}
    
    public TipoIdentificacion(int idTipoIdentificacion, String nombre, String sigla) {
        this.idTipoIdentificacion = idTipoIdentificacion;
        this.nombre = nombre;
        this.sigla = sigla;
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdTipoIdentificacion() { return idTipoIdentificacion; }
    public void setIdTipoIdentificacion(int idTipoIdentificacion) { 
        this.idTipoIdentificacion = idTipoIdentificacion; 
    }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    
    @Override
    public String toString() {
        return sigla + " - " + nombre;
    }
}