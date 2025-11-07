package org.docencia.hotel.model;

import jakarta.persistence.*;
import java.util.Objects;

/**
 * Representa una reserva (booking) realizada por un huesped en una habitacion.
 * 
 * Esta entidad almacena la informacion basica de la reserva, incluyendo el
 * identificador unico, la habitacion reservada, el huesped que realiza la
 * reserva,
 * y las fechas de check-in y check-out.
 */
@Entity
@Table(name = "booking")
public class Booking {

    /**
     * Identificador unico de la reserva.
     */
    @Id
    @Column(name = "id")
    private String id;

    /**
     * Habitacion asociada a la reserva.
     */
    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    /**
     * Huesped que realiza la reserva.
     */
    @ManyToOne
    @JoinColumn(name = "guest_id", nullable = false)
    private Guest guest;

    /**
     * Fecha de entrada (check-in) de la reserva.
     */
    @Column(name = "check_in", nullable = false)
    private String checkIn;

    /**
     * Fecha de salida (check-out) de la reserva.
     */
    @Column(name = "check_out", nullable = false)
    private String checkOut;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Booking() {
    }

    /**
     * Crea una nueva reserva con los valores especificados.
     *
     * @param id       identificador unico de la reserva
     * @param room     habitacion asociada
     * @param guest    huesped que realiza la reserva
     * @param checkIn  fecha de check-in
     * @param checkOut fecha de check-out
     */
    public Booking(String id, Room room, Guest guest, String checkIn, String checkOut) {
        this.id = id;
        this.room = room;
        this.guest = guest;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }

    /**
     * Compara esta reserva con otro objeto para determinar si son iguales.
     * 
     * Dos reservas se consideran iguales si tienen el mismo identificador.
     *
     * @param o objeto a comparar
     * @return true si representan la misma reserva, false en caso contrario
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Booking))
            return false;
        Booking booking = (Booking) o;
        return Objects.equals(id, booking.id);
    }

    /**
     * Devuelve el codigo hash de la reserva.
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
