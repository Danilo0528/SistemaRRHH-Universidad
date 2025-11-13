package com.universidad.rrhh.dao.impl;

import com.universidad.rrhh.config.DatabaseConfig;
import com.universidad.rrhh.exception.DatabaseException;
import com.universidad.rrhh.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para Tipo de Identificación
 */
public class TipoIdentificacionDAO {
    
    private Connection connection;
    
    public TipoIdentificacionDAO() {
        this.connection = DatabaseConfig.getInstance().getConnection();
    }
    
    public List<TipoIdentificacion> findAll() throws DatabaseException {
        String sql = "SELECT * FROM tipo_identificacion WHERE activo = true ORDER BY nombre";
        List<TipoIdentificacion> tipos = new ArrayList<>();
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                TipoIdentificacion tipo = new TipoIdentificacion();
                tipo.setIdTipoIdentificacion(rs.getInt("id_tipo_identificacion"));
                tipo.setNombre(rs.getString("nombre"));
                tipo.setSigla(rs.getString("sigla"));
                tipo.setActivo(rs.getBoolean("activo"));
                tipos.add(tipo);
            }
            
            return tipos;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al listar tipos de identificación", e);
        }
    }
}