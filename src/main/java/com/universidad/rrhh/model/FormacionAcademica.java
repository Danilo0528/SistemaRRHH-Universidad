package com.universidad.rrhh.model;

/**
 * Clase modelo para Formación Académica
 */
public class FormacionAcademica {
    private int idFormacion;
    private int idFuncionario;
    private String universidad;
    private NivelEstudio nivelEstudio;
    private String titulo;
    private Integer anioGraduacion;
    private boolean activo;
    
    public FormacionAcademica() {
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdFormacion() { return idFormacion; }
    public void setIdFormacion(int idFormacion) { this.idFormacion = idFormacion; }
    
    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { 
        this.idFuncionario = idFuncionario; 
    }
    
    public String getUniversidad() { return universidad; }
    public void setUniversidad(String universidad) { this.universidad = universidad; }
    
    public NivelEstudio getNivelEstudio() { return nivelEstudio; }
    public void setNivelEstudio(NivelEstudio nivelEstudio) { 
        this.nivelEstudio = nivelEstudio; 
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public Integer getAnioGraduacion() { return anioGraduacion; }
    public void setAnioGraduacion(Integer anioGraduacion) { 
        this.anioGraduacion = anioGraduacion; 
    }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}