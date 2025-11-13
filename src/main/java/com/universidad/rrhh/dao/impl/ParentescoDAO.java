package com.universidad.rrhh.dao.impl;

import com.universidad.rrhh.config.DatabaseConfig;
import com.universidad.rrhh.exception.DatabaseException;
import com.universidad.rrhh.model.Parentesco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para Parentesco
 */
public class ParentescoDAO {
    
    private Connection connection;
    
    public ParentescoDAO() {
        this.connection = DatabaseConfig.getInstance().getConnection();
    }
    
    public List<Parentesco> findAll() throws DatabaseException {
        String sql = "SELECT * FROM parentesco WHERE activo = true ORDER BY nombre";
        List<Parentesco> parentescos = new ArrayList<>();
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Parentesco parentesco = new Parentesco();
                parentesco.setIdParentesco(rs.getInt("id_parentesco"));
                parentesco.setNombre(rs.getString("nombre"));
                parentesco.setActivo(rs.getBoolean("activo"));
                parentescos.add(parentesco);
            }
            
            return parentescos;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al listar tipos de parentesco", e);
        }
    }
}