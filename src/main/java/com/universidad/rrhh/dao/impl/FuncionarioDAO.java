package com.universidad.rrhh.dao.impl;

import com.universidad.rrhh.config.DatabaseConfig;
import com.universidad.rrhh.dao.GenericDAO;
import com.universidad.rrhh.exception.*;
import com.universidad.rrhh.model.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del DAO para Funcionario
 */
public class FuncionarioDAO implements GenericDAO<Funcionario> {
    
    private Connection connection;
    
    public FuncionarioDAO() {
        this.connection = DatabaseConfig.getInstance().getConnection();
    }
    
    @Override
    public int insert(Funcionario funcionario) throws DatabaseException {
        String sql = "INSERT INTO funcionario (id_tipo_identificacion, numero_identificacion, " +
                    "nombres, apellidos, id_estado_civil, sexo, direccion, telefono, " +
                    "fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            // Verificar si ya existe el número de identificación
            if (existeNumeroIdentificacion(funcionario.getNumeroIdentificacion())) {
                throw new DuplicateException("número de identificación", 
                    funcionario.getNumeroIdentificacion());
            }
            
            // Validar datos
            validarFuncionario(funcionario);
            
            PreparedStatement stmt = connection.prepareStatement(sql, 
                Statement.RETURN_GENERATED_KEYS);
            
            stmt.setInt(1, funcionario.getTipoIdentificacion().getIdTipoIdentificacion());
            stmt.setString(2, funcionario.getNumeroIdentificacion());
            stmt.setString(3, funcionario.getNombres());
            stmt.setString(4, funcionario.getApellidos());
            stmt.setInt(5, funcionario.getEstadoCivil().getIdEstadoCivil());
            stmt.setString(6, String.valueOf(funcionario.getSexo()));
            stmt.setString(7, funcionario.getDireccion());
            stmt.setString(8, funcionario.getTelefono());
            stmt.setDate(9, Date.valueOf(funcionario.getFechaNacimiento()));
            
            int filasAfectadas = stmt.executeUpdate();
            
            if (filasAfectadas == 0) {
                throw new DatabaseException("No se pudo insertar el funcionario");
            }
            
            // Obtener el ID generado
            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1);
            } else {
                throw new DatabaseException("No se pudo obtener el ID generado");
            }
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al insertar funcionario", e);
        } catch (ValidationException e) {
            throw new DatabaseException("Error de validación: " + e.getMessage(), e);
        } catch (DuplicateException e) {
            throw new DatabaseException(e.getMessage(), e);
        }
    }
    
    @Override
    public boolean update(Funcionario funcionario) throws DatabaseException, NotFoundException {
        String sql = "UPDATE funcionario SET id_tipo_identificacion = ?, " +
                    "numero_identificacion = ?, nombres = ?, apellidos = ?, " +
                    "id_estado_civil = ?, sexo = ?, direccion = ?, telefono = ?, " +
                    "fecha_nacimiento = ? WHERE id_funcionario = ?";
        
        try {
            // Verificar si existe el funcionario
            if (!existeFuncionario(funcionario.getIdFuncionario())) {
                throw new NotFoundException("Funcionario", funcionario.getIdFuncionario());
            }
            
            // Verificar duplicados (excepto el mismo registro)
            if (existeNumeroIdentificacionExceptoId(funcionario.getNumeroIdentificacion(), 
                    funcionario.getIdFuncionario())) {
                throw new DuplicateException("número de identificación", 
                    funcionario.getNumeroIdentificacion());
            }
            
            // Validar datos
            validarFuncionario(funcionario);
            
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setInt(1, funcionario.getTipoIdentificacion().getIdTipoIdentificacion());
            stmt.setString(2, funcionario.getNumeroIdentificacion());
            stmt.setString(3, funcionario.getNombres());
            stmt.setString(4, funcionario.getApellidos());
            stmt.setInt(5, funcionario.getEstadoCivil().getIdEstadoCivil());
            stmt.setString(6, String.valueOf(funcionario.getSexo()));
            stmt.setString(7, funcionario.getDireccion());
            stmt.setString(8, funcionario.getTelefono());
            stmt.setDate(9, Date.valueOf(funcionario.getFechaNacimiento()));
            stmt.setInt(10, funcionario.getIdFuncionario());
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al actualizar funcionario", e);
        } catch (ValidationException e) {
            throw new DatabaseException("Error de validación: " + e.getMessage(), e);
        } catch (DuplicateException e) {
            throw new DatabaseException(e.getMessage(), e);
        }
    }
    
    @Override
    public boolean delete(int id) throws DatabaseException, NotFoundException {
        String sql = "DELETE FROM funcionario WHERE id_funcionario = ?";
        
        try {
            // Verificar si existe el funcionario
            if (!existeFuncionario(id)) {
                throw new NotFoundException("Funcionario", id);
            }
            
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            
            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al eliminar funcionario. " +
                "Verifique que no tenga relaciones dependientes.", e);
        }
    }
    
    @Override
    public Funcionario findById(int id) throws DatabaseException, NotFoundException {
        String sql = "SELECT f.*, ti.nombre as tipo_nombre, ti.sigla as tipo_sigla, " +
                    "ec.nombre as estado_civil_nombre " +
                    "FROM funcionario f " +
                    "INNER JOIN tipo_identificacion ti ON f.id_tipo_identificacion = ti.id_tipo_identificacion " +
                    "INNER JOIN estado_civil ec ON f.id_estado_civil = ec.id_estado_civil " +
                    "WHERE f.id_funcionario = ?";
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapearFuncionario(rs);
            } else {
                throw new NotFoundException("Funcionario", id);
            }
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al buscar funcionario", e);
        }
    }
    
    @Override
    public List<Funcionario> findAll() throws DatabaseException {
        String sql = "SELECT f.*, ti.nombre as tipo_nombre, ti.sigla as tipo_sigla, " +
                    "ec.nombre as estado_civil_nombre " +
                    "FROM funcionario f " +
                    "INNER JOIN tipo_identificacion ti ON f.id_tipo_identificacion = ti.id_tipo_identificacion " +
                    "INNER JOIN estado_civil ec ON f.id_estado_civil = ec.id_estado_civil " +
                    "WHERE f.activo = true " +
                    "ORDER BY f.apellidos, f.nombres";

        System.out.println("DEBUG: Ejecutando consulta findAll: " + sql);
        List<Funcionario> funcionarios = new ArrayList<>();

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            int contador = 0;
            while (rs.next()) {
                contador++;
                System.out.println("DEBUG: Procesando funcionario #" + contador + " - ID: " + rs.getInt("id_funcionario"));
                funcionarios.add(mapearFuncionario(rs));
            }

            System.out.println("DEBUG: Total funcionarios encontrados: " + funcionarios.size());
            return funcionarios;

        } catch (SQLException e) {
            System.err.println("DEBUG: Error SQL en findAll: " + e.getMessage());
            e.printStackTrace();
            throw new DatabaseException("Error al listar funcionarios", e);
        }
    }
    
    /**
     * Busca funcionarios por nombre o apellido
     */
    public List<Funcionario> buscarPorNombre(String criterio) throws DatabaseException {
        String sql = "SELECT f.*, ti.nombre as tipo_nombre, ti.sigla as tipo_sigla, " +
                    "ec.nombre as estado_civil_nombre " +
                    "FROM funcionario f " +
                    "INNER JOIN tipo_identificacion ti ON f.id_tipo_identificacion = ti.id_tipo_identificacion " +
                    "INNER JOIN estado_civil ec ON f.id_estado_civil = ec.id_estado_civil " +
                    "WHERE f.activo = true AND " +
                    "(LOWER(f.nombres) LIKE ? OR LOWER(f.apellidos) LIKE ? OR " +
                    "f.numero_identificacion LIKE ?) " +
                    "ORDER BY f.apellidos, f.nombres";
        
        List<Funcionario> funcionarios = new ArrayList<>();
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            String patron = "%" + criterio.toLowerCase() + "%";
            stmt.setString(1, patron);
            stmt.setString(2, patron);
            stmt.setString(3, patron);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                funcionarios.add(mapearFuncionario(rs));
            }
            
            return funcionarios;
            
        } catch (SQLException e) {
            throw new DatabaseException("Error al buscar funcionarios", e);
        }
    }
    
    // Métodos auxiliares privados
    
    private Funcionario mapearFuncionario(ResultSet rs) throws SQLException {
        Funcionario f = new Funcionario();
        f.setIdFuncionario(rs.getInt("id_funcionario"));
        
        TipoIdentificacion tipo = new TipoIdentificacion(
            rs.getInt("id_tipo_identificacion"),
            rs.getString("tipo_nombre"),
            rs.getString("tipo_sigla")
        );
        f.setTipoIdentificacion(tipo);
        
        f.setNumeroIdentificacion(rs.getString("numero_identificacion"));
        f.setNombres(rs.getString("nombres"));
        f.setApellidos(rs.getString("apellidos"));
        
        EstadoCivil ec = new EstadoCivil(
            rs.getInt("id_estado_civil"),
            rs.getString("estado_civil_nombre")
        );
        f.setEstadoCivil(ec);
        
        f.setSexo(rs.getString("sexo").charAt(0));
        f.setDireccion(rs.getString("direccion"));
        f.setTelefono(rs.getString("telefono"));
        
        Date fechaNac = rs.getDate("fecha_nacimiento");
        if (fechaNac != null) {
            f.setFechaNacimiento(fechaNac.toLocalDate());
        }
        
        // Nota: La columna fecha_registro no existe en el esquema actual
        // Se usa fecha_creacion como alternativa si existe
        try {
            Timestamp fechaReg = rs.getTimestamp("fecha_creacion");
            if (fechaReg != null) {
                f.setFechaRegistro(fechaReg.toLocalDateTime().toLocalDate());
            }
        } catch (SQLException e) {
            // Si tampoco existe fecha_creacion, se deja como null
            System.out.println("DEBUG: Columna fecha_creacion tampoco encontrada, dejando fecha_registro como null");
        }
        
        f.setActivo(rs.getBoolean("activo"));
        
        return f;
    }
    
    private boolean existeFuncionario(int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM funcionario WHERE id_funcionario = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();
        rs.next();
        return rs.getInt(1) > 0;
    }
    
    private boolean existeNumeroIdentificacion(String numero) throws SQLException {
        String sql = "SELECT COUNT(*) FROM funcionario WHERE numero_identificacion = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, numero);
        ResultSet rs = stmt.executeQuery();
        rs.next();
        return rs.getInt(1) > 0;
    }
    
    private boolean existeNumeroIdentificacionExceptoId(String numero, int id) 
            throws SQLException {
        String sql = "SELECT COUNT(*) FROM funcionario " +
                    "WHERE numero_identificacion = ? AND id_funcionario != ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, numero);
        stmt.setInt(2, id);
        ResultSet rs = stmt.executeQuery();
        rs.next();
        return rs.getInt(1) > 0;
    }
    
    private void validarFuncionario(Funcionario f) throws ValidationException {
        if (f.getTipoIdentificacion() == null) {
            throw new ValidationException("tipo_identificacion", 
                "Debe seleccionar un tipo de identificación");
        }
        
        if (f.getNumeroIdentificacion() == null || 
                f.getNumeroIdentificacion().trim().isEmpty()) {
            throw new ValidationException("numero_identificacion", 
                "El número de identificación es obligatorio");
        }
        
        if (f.getNombres() == null || f.getNombres().trim().isEmpty()) {
            throw new ValidationException("nombres", "Los nombres son obligatorios");
        }
        
        if (f.getApellidos() == null || f.getApellidos().trim().isEmpty()) {
            throw new ValidationException("apellidos", "Los apellidos son obligatorios");
        }
        
        if (f.getEstadoCivil() == null) {
            throw new ValidationException("estado_civil", 
                "Debe seleccionar un estado civil");
        }
        
        if (f.getSexo() != 'M' && f.getSexo() != 'F') {
            throw new ValidationException("sexo", 
                "El sexo debe ser 'M' (Masculino) o 'F' (Femenino)");
        }
        
        if (f.getFechaNacimiento() == null) {
            throw new ValidationException("fecha_nacimiento", 
                "La fecha de nacimiento es obligatoria");
        }
        
        // Validar que la fecha de nacimiento no sea futura
        if (f.getFechaNacimiento().isAfter(LocalDate.now())) {
            throw new ValidationException("fecha_nacimiento", 
                "La fecha de nacimiento no puede ser futura");
        }
        
        // Validar edad mínima (18 años)
        LocalDate fechaMinima = LocalDate.now().minusYears(18);
        if (f.getFechaNacimiento().isAfter(fechaMinima)) {
            throw new ValidationException("fecha_nacimiento", 
                "El funcionario debe tener al menos 18 años");
        }
    }
}