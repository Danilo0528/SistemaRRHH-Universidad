package com.universidad.rrhh.dao.impl;

import com.universidad.rrhh.config.DatabaseConfig;
import com.universidad.rrhh.exception.DatabaseException;
import com.universidad.rrhh.model.NivelEstudio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para Nivel de Estudio
 */
public class NivelEstudioDAO {
    
    private Connection connection;
    
    public NivelEstudioDAO() {
        this.connection = DatabaseConfig.getInstance().getConnection();
    }
    
    public List<NivelEstudio> findAll() throws DatabaseException {
        String sql = "SELECT * FROM nivel_estudio WHERE activo = true ORDER BY nombre";
        List<NivelEstudio> niveles = new ArrayList<>();
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                NivelEstudio nivel = new NivelEstudio();
                nivel.setIdNivelEstudio(rs.getInt("id_nivel_estudio"));
                nivel.setNombre(rs.getString("nombre"));
                nivel.setActivo(rs.getBoolean("activo"));
                niveles.add(nivel);
            }
            
            return niveles;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al listar niveles de estudio", e);
        }
    }
}