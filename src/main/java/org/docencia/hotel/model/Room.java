package org.docencia.hotel.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Representa una habitacion dentro de un hotel.
 * 
 * Esta entidad almacena informacion basica de una habitacion, incluyendo
 * su identificador, numero, tipo, precio por noche y el hotel al que pertenece.
 */
@Entity
@Table(name = "room")
public class Room {
    /**
     * Identificador unico del hotel.
     */
    @Id
    @Column(name = "id")
    private String id;

    /**
     * Numero interno de la habitacion dentro del hotel.
     */
    @Column(name = "number")
    private String roomNumber;

    /**
     * Tipo de habitacion (por ejemplo, sencilla, doble, suite, etc).
     */
    @Column(name = "type")
    private String type;

    /**
     * Precio por noche de la habitacion.
     */
    @Column(name = "price_per_night")
    private double price;

    /**
     * Referencia al hotel al que pertenece la habitacion.
     */
    @ManyToOne
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Room() {}

    /**
     * Crea una nueva instancia de Room con los valores especificados.
     *
     * @param roomNumber numero interno de la habitacion
     * @param type       tipo o categoria de la habitacion
     * @param price      precio por noche
     */
    public Room(String roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
    }

    /**
     * Devuelve el identificador de la habitacion.
     *
     * @return identificador unico
     */
    public String getId() {
        return id;
    }

    /**
     * Asigna el identificador de la habitacion.
     *
     * @param id identificador unico
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Devuelve el numero interno de la habitacion.
     *
     * @return numero de habitacion
     */
    public String getRoomNumber() {
        return roomNumber;
    }

    /**
     * Asigna el numero interno de la habitacion.
     *
     * @param roomNumber numero de habitacion
     */
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    /**
     * Devuelve el precio por noche.
     *
     * @return precio por noche
     */
    public double getPrice() {
        return price;
    }

    /**
     * Asigna el precio por noche.
     *
     * @param price precio por noche
     */
    public void setPrice(double price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    /**
     * Asigna el tipo de habitacion.
     *
     * @param type tipo de habitacion
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Devuelve el hotel al que pertenece la habitacion.
     *
     * @return hotel asociado
     */
    public Hotel getHotel() {
        return hotel;
    }

    /**
     * Asigna el hotel al que pertenece la habitacion.
     *
     * @param hotel hotel asociado
     */
    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    } 

    /**
     * Compara esta habitacion con otro objeto para determinar si son iguales.
     * 
     * Dos habitaciones se consideran iguales si tienen el mismo identificador.
     *
     * @param o objeto a comparar
     * @return true si representan la misma habitacion, false en caso contrario
     */
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof Room)) {
            return false;
        }
        Room room = (Room) o;
        return Objects.equals(id, room.id);
    }

    /**
     * Devuelve el codigo hash de la habitacion.
     * 
     * El valor se calcula a partir del identificador, asegurando consistencia
     * con el metodo equals.
     *
     * @return codigo hash basado en el identificador
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
