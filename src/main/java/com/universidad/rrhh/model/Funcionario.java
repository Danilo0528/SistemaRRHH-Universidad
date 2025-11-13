package com.universidad.rrhh.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase modelo para Funcionario
 */
public class Funcionario {
    private int idFuncionario;
    private TipoIdentificacion tipoIdentificacion;
    private String numeroIdentificacion;
    private String nombres;
    private String apellidos;
    private EstadoCivil estadoCivil;
    private char sexo;
    private String direccion;
    private String telefono;
    private LocalDate fechaNacimiento;
    private LocalDate fechaRegistro;
    private boolean activo;
    
    // Relaciones
    private List<GrupoFamiliar> grupoFamiliar;
    private List<FormacionAcademica> formacionAcademica;
    
    public Funcionario() {
        this.grupoFamiliar = new ArrayList<>();
        this.formacionAcademica = new ArrayList<>();
        this.activo = true;
    }
    
    // Getters y Setters
    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { 
        this.idFuncionario = idFuncionario; 
    }
    
    public TipoIdentificacion getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(TipoIdentificacion tipoIdentificacion) { 
        this.tipoIdentificacion = tipoIdentificacion; 
    }
    
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { 
        this.numeroIdentificacion = numeroIdentificacion; 
    }
    
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    public EstadoCivil getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(EstadoCivil estadoCivil) { 
        this.estadoCivil = estadoCivil; 
    }
    
    public char getSexo() { return sexo; }
    public void setSexo(char sexo) { this.sexo = sexo; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { 
        this.fechaNacimiento = fechaNacimiento; 
    }
    
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { 
        this.fechaRegistro = fechaRegistro; 
    }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    
    public List<GrupoFamiliar> getGrupoFamiliar() { return grupoFamiliar; }
    public void setGrupoFamiliar(List<GrupoFamiliar> grupoFamiliar) { 
        this.grupoFamiliar = grupoFamiliar; 
    }
    
    public List<FormacionAcademica> getFormacionAcademica() { 
        return formacionAcademica; 
    }
    public void setFormacionAcademica(List<FormacionAcademica> formacionAcademica) { 
        this.formacionAcademica = formacionAcademica; 
    }
    
    @Override
    public String toString() {
        return numeroIdentificacion + " - " + getNombreCompleto();
    }
}
