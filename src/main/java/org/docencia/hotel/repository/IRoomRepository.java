package org.docencia.hotel.repository;

import java.util.Set;

import org.docencia.hotel.model.Room;

/**
 * Define las operaciones de acceso a datos para la entidad {@link Room}.
 * 
 * Esta interfaz permite realizar operaciones basicas de gestion de
 * habitaciones,
 * incluyendo la busqueda, creacion, actualizacion y eliminacion de registros.
 * 
 * Las implementaciones concretas pueden basarse en diferentes tecnologias de
 * persistencia, como JPA, JDBC o almacenamiento en memoria.
 */
public interface IRoomRepository {

    /**
     * Verifica si existe una habitacion con el identificador especificado.
     *
     * @param id identificador unico de la habitacion
     * @return true si la habitacion existe, false en caso contrario
     */
    boolean exists(String id);

    /**
     * Busca una habitacion segun su identificador unico.
     *
     * @param id identificador unico de la habitacion
     * @return la instancia de {@link Room} correspondiente, o null si no existe
     */
    Room findById(String id);

    /**
     * Obtiene todas las habitaciones registradas en el sistema.
     *
     * @return un conjunto que contiene todas las habitaciones; puede ser vacio
     */
    Set<Room> findAll();

    /**
     * Guarda o actualiza la informacion de una habitacion.
     * 
     * Si la habitacion ya existe, se actualiza su informacion.
     * Si no existe, se crea un nuevo registro.
     *
     * @param hotel instancia de {@link Room} que se desea almacenar
     * @return la habitacion guardada, incluyendo los posibles cambios aplicados
     */
    Room save(Room hotel);

    /**
     * Elimina una habitacion segun su identificador.
     *
     * @param id identificador unico de la habitacion
     * @return true si la habitacion fue eliminada, false si no existia
     */
    boolean deleteById(String id);

    /**
     * Obtiene todas las habitaciones asociadas a un hotel especifico.
     *
     * @param hotelId identificador unico del hotel
     * @return un conjunto con las habitaciones pertenecientes al hotel indicado;
     *         puede ser vacio si no existen habitaciones asociadas
     */
    Set<Room> findByHotelId(String hotelId);
}
