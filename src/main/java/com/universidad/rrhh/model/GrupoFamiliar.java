package com.universidad.rrhh.model;

import java.time.LocalDate;

/**
 * Clase modelo para Grupo Familiar
 */
public class GrupoFamiliar {
    private int idGrupoFamiliar;
    private int idFuncionario;
    private Parentesco parentesco;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private boolean activo;
    
    public GrupoFamiliar() {
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdGrupoFamiliar() { return idGrupoFamiliar; }
    public void setIdGrupoFamiliar(int idGrupoFamiliar) { 
        this.idGrupoFamiliar = idGrupoFamiliar; 
    }
    
    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { 
        this.idFuncionario = idFuncionario; 
    }
    
    public Parentesco getParentesco() { return parentesco; }
    public void setParentesco(Parentesco parentesco) { this.parentesco = parentesco; }
    
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { 
        this.fechaNacimiento = fechaNacimiento; 
    }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}