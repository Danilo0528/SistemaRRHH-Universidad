package com.universidad.rrhh.dao.impl;

import com.universidad.rrhh.config.DatabaseConfig;
import com.universidad.rrhh.exception.DatabaseException;
import com.universidad.rrhh.model.EstadoCivil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para Estado Civil
 */
public class EstadoCivilDAO {
    
    private Connection connection;
    
    public EstadoCivilDAO() {
        this.connection = DatabaseConfig.getInstance().getConnection();
    }
    
    public List<EstadoCivil> findAll() throws DatabaseException {
        String sql = "SELECT * FROM estado_civil WHERE activo = true ORDER BY nombre";
        List<EstadoCivil> estados = new ArrayList<>();
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                EstadoCivil estado = new EstadoCivil();
                estado.setIdEstadoCivil(rs.getInt("id_estado_civil"));
                estado.setNombre(rs.getString("nombre"));
                estado.setActivo(rs.getBoolean("activo"));
                estados.add(estado);
            }
            
            return estados;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al listar estados civiles", e);
        }
    }
}