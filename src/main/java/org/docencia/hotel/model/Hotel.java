package org.docencia.hotel.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.Set;

/**
 * Representa un hotel dentro del sistema de gestión.
 * 
 * Esta entidad mapea la información básica de un hotel, incluyendo su
 * identificador, nombre y dirección. Se utiliza en la capa de persistencia
 * mediante JPA.
 */
@Entity
@Table(name = "hotel")
public class Hotel {
    /**
     * Identificador único del hotel.
     */
    @Id
    @Column(name = "id")
    private String id;

    /**
     * Nombre del hotel.
     */
    @Column(name = "name")
    private String name;

    /**
     * Dirección física del hotel.
     */
    @Column(name = "address")
    private String address;

    /*
     * Havitaciones asociadas al hotel (relación uno a muchos).
     */
    @OneToMany(mappedBy = "hotel")
    private Set<Room> rooms;


    /**
     * Constructor vacío requerido por JPA.
     */
    public Hotel() {
    }

    /**
     * Crea una instancia de {@code Hotel} con los valores especificados.
     *
     * @param id      identificador único del hotel
     * @param name    nombre del hotel
     * @param address dirección física del hotel
     */
    public Hotel(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    /**
     * Obtiene el identificador del hotel.
     *
     * @return el identificador único
     */
    public String getId() {
        return id;
    }

    /**
     * Establece el identificador del hotel.
     *
     * @param id nuevo identificador
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del hotel.
     *
     * @return el nombre del hotel
     */
    public String getName() {
        return name;
    }

    /**
     * Establece el nombre del hotel.
     *
     * @param name nuevo nombre del hotel
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtiene la dirección física del hotel.
     *
     * @return la dirección del hotel
     */
    public String getAddress() {
        return address;
    }

    /**
     * Establece la dirección del hotel.
     *
     * @param address nueva dirección del hotel
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Obtiene las habitaciones asociadas al hotel.
     * 
     * @return conjunto de habitaciones del hotel
     */
    public Set<Room> getRoom() {
        return rooms;
    }

    /**
     * Establece las habitaciones asociadas al hotel.
     * 
     * @param rooms conjunto de habitaciones a asociar
     */
    public void setRoom(Set<Room> rooms) {
        this.rooms = rooms;
    }

    /**
     * Compara este hotel con otro objeto para determinar si son iguales.
     * 
     * Dos instancias de {@code Hotel} se consideran iguales si tienen el mismo
     * identificador.
     * 
     * @param o el objeto a comparar
     * @return {@code true} si ambos objetos representan el mismo hotel, de lo
     *         contrario {@code false}
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Hotel))
            return false;
        Hotel hotel = (Hotel) o;
        return Objects.equals(id, hotel.id);
    }

    /**
     * Devuelve el código hash del hotel.
     * 
     * El valor se calcula únicamente a partir del identificador, garantizando
     * coherencia
     * con el método {@link #equals(Object)}.
     *
     * @return el código hash basado en el identificador
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Devuelve una representación en texto del hotel.
     * 
     * Incluye el identificador, nombre y dirección en formato legible.
     *
     * @return una cadena con los valores del hotel
     */
    @Override
    public String toString() {
        return "Hotel{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public Set<Room> getRooms() {
        return rooms;
    }

    public void setRooms(Set<Room> rooms) {
        this.rooms = rooms;
    }
}
