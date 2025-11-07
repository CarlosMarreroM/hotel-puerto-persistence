package org.docencia.hotel.repository;

import java.util.Set;

import org.docencia.hotel.model.Hotel;
import org.docencia.hotel.model.Room;

/**
 * Define las operaciones básicas para el manejo de entidades {@link Hotel}.
 * 
 * Esta interfaz actúa como una capa de acceso a datos, permitiendo realizar
 * operaciones CRUD (crear, leer, actualizar y eliminar) sobre los hoteles
 * registrados en el sistema.
 *
 */
public interface IRoomRepository {
    boolean exists(String id);
    Room findById(String id);
    Set<Room> findAll();
    Room save(Room hotel);
    boolean deleteById(String id);
}
