package com.universidad.rrhh.dao;

import com.universidad.rrhh.exception.DatabaseException;
import com.universidad.rrhh.exception.NotFoundException;
import java.util.List;

/**
 * Interfaz genérica para operaciones CRUD
 * @param <T> Tipo de entidad
 */
public interface GenericDAO<T> {
    
    /**
     * Inserta una nueva entidad en la base de datos
     * @param entity Entidad a insertar
     * @return ID generado para la entidad
     * @throws DatabaseException si ocurre un error en la base de datos
     */
    int insert(T entity) throws DatabaseException;
    
    /**
     * Actualiza una entidad existente
     * @param entity Entidad con los datos actualizados
     * @return true si la actualización fue exitosa
     * @throws DatabaseException si ocurre un error en la base de datos
     * @throws NotFoundException si no se encuentra la entidad
     */
    boolean update(T entity) throws DatabaseException, NotFoundException;
    
    /**
     * Elimina una entidad por su ID
     * @param id ID de la entidad a eliminar
     * @return true si la eliminación fue exitosa
     * @throws DatabaseException si ocurre un error en la base de datos
     * @throws NotFoundException si no se encuentra la entidad
     */
    boolean delete(int id) throws DatabaseException, NotFoundException;
    
    /**
     * Busca una entidad por su ID
     * @param id ID de la entidad a buscar
     * @return La entidad encontrada
     * @throws DatabaseException si ocurre un error en la base de datos
     * @throws NotFoundException si no se encuentra la entidad
     */
    T findById(int id) throws DatabaseException, NotFoundException;
    
    /**
     * Obtiene todas las entidades
     * @return Lista de todas las entidades
     * @throws DatabaseException si ocurre un error en la base de datos
     */
    List<T> findAll() throws DatabaseException;
}