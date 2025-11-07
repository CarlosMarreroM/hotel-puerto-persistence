package org.docencia.hotel.repository;

import java.util.Set;
import org.docencia.hotel.model.Guest;

/**
 * Define las operaciones de acceso a datos para la entidad {@link Guest}.
 * 
 * Esta interfaz permite realizar operaciones basicas de gestion de huespedes,
 * incluyendo la busqueda, creacion, actualizacion y eliminacion de registros.
 * 
 * Las implementaciones concretas pueden basarse en diferentes tecnologias de
 * persistencia, como JPA, JDBC o almacenamiento en memoria.
 */
public interface IGuestRepository {

    /**
     * Verifica si existe un huesped con el identificador especificado.
     *
     * @param id identificador unico del huesped
     * @return true si el huesped existe, false en caso contrario
     */
    boolean exists(String id);

    /**
     * Busca un huesped segun su identificador unico.
     *
     * @param id identificador unico del huesped
     * @return la instancia de {@link Guest} correspondiente, o null si no existe
     */
    Guest findById(String id);

    /**
     * Obtiene todos los huespedes registrados en el sistema.
     *
     * @return un conjunto que contiene todos los huespedes; puede ser vacio
     */
    Set<Guest> findAll();

    /**
     * Guarda o actualiza la informacion de un huesped.
     * 
     * Si el huesped ya existe, se actualiza su informacion.
     * Si no existe, se crea un nuevo registro.
     *
     * @param guest instancia de {@link Guest} que se desea almacenar
     * @return el huesped guardado, incluyendo los posibles cambios aplicados
     */
    Guest save(Guest guest);

    /**
     * Elimina un huesped segun su identificador.
     *
     * @param id identificador unico del huesped
     * @return true si el huesped fue eliminado, false si no existia
     */
    boolean deleteById(String id);
}
