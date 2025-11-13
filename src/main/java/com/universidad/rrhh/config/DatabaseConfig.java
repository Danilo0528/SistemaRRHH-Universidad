package com.universidad.rrhh.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de configuración para la conexión a la base de datos
 * Implementa el patrón Singleton
 */
public class DatabaseConfig {
    
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Danilo05";
    private static final String DRIVER = "org.postgresql.Driver";
    
    private static DatabaseConfig instance;
    private Connection connection;
    
    /**
     * Constructor privado para implementar Singleton
     */
    private DatabaseConfig() {
        try {
            System.out.println("DEBUG: Cargando driver PostgreSQL...");
            Class.forName(DRIVER);
            System.out.println("DEBUG: Driver cargado exitosamente");
            System.out.println("DEBUG: Intentando conectar a: " + URL + " con usuario: " + USER);
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("DEBUG: Conexión exitosa a la base de datos");
        } catch (ClassNotFoundException e) {
            System.err.println("DEBUG: Error al cargar el driver de PostgreSQL: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al cargar el driver de PostgreSQL: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("DEBUG: Error al conectar a la base de datos: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error al conectar a la base de datos: " + e.getMessage());
        }
    }
    
    /**
     * Obtiene la instancia única de DatabaseConfig
     */
    public static DatabaseConfig getInstance() {
        if (instance == null || instance.connection == null) {
            synchronized (DatabaseConfig.class) {
                if (instance == null || instance.connection == null) {
                    instance = new DatabaseConfig();
                }
            }
        }
        return instance;
    }
    
    /**
     * Obtiene la conexión a la base de datos
     */
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener conexión: " + e.getMessage());
        }
        return connection;
    }
    
    /**
     * Cierra la conexión a la base de datos
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}