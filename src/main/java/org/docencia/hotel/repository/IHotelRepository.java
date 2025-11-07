package org.docencia.hotel.repository;

import java.util.Set;

import org.docencia.hotel.model.Hotel;

/**
 * Define las operaciones básicas para el manejo de entidades {@link Hotel}.
 * 
 * Esta interfaz actúa como una capa de acceso a datos, permitiendo realizar
 * operaciones CRUD (crear, leer, actualizar y eliminar) sobre los hoteles
 * registrados en el sistema.
 *
 */
public interface IHotelRepository {
    /**
     * Verifica si existe un hotel con el identificador especificado.
     *
     * @param id identificador único del hotel a verificar
     * @return {@code true} si el hotel existe, de lo contrario {@code false}
     */

    boolean exists(String id);

    /**
     * Busca y devuelve un hotel según su identificador.
     *
     * @param id identificador único del hotel
     * @return la instancia de {@link Hotel} correspondiente, o {@code null} si no
     *         existe
     */
    Hotel findById(String id);

    /**
     * Obtiene todos los hoteles registrados.
     *
     * @return un conjunto con todas las instancias de {@link Hotel};
     *         puede ser un conjunto vacío si no hay registros
     */
    Set<Hotel> findAll();

    /**
     * Guarda o actualiza un hotel en el repositorio.
     * 
     * Si el identificador ya existe, la información del hotel se actualiza.
     * Si no existe, se crea un nuevo registro.
     *
     * @param hotel la instancia de {@link Hotel} a guardar
     * @return el hotel almacenado, incluyendo los posibles cambios aplicados
     *         por el repositorio
     */
    Hotel save(Hotel hotel);

    /**
     * Elimina un hotel según su identificador.
     *
     * @param id identificador único del hotel a eliminar
     * @return {@code true} si el hotel fue eliminado, {@code false} si no existía
     */
    boolean deleteById(String id);
}
