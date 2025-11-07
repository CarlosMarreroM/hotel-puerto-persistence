package org.docencia.hotel.model;

import jakarta.persistence.*;
import java.util.Objects;

/**
 * Representa un huesped en el sistema hotelero.
 * 
 * Esta entidad almacena informacion basica de un huesped, incluyendo su
 * identificador unico, nombre completo, correo electronico y telefono.
 */
@Entity
@Table(name = "guest")
public class Guest {

    /**
     * Identificador unico del huesped.
     */
    @Id
    @Column(name = "id")
    private String id;

    /**
     * Nombre completo del huesped.
     */
    @Column(name = "full_name")
    private String fullName;

    /**
     * Correo electronico del huesped.
     */
    @Column(name = "email", unique = true)
    private String email;

    /**
     * Numero de telefono del huesped.
     */
    @Column(name = "phone")
    private String phone;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Guest() {
    }

    /**
     * Crea un nuevo huesped con los valores especificados.
     *
     * @param id       identificador unico del huesped
     * @param fullName nombre completo
     * @param email    correo electronico
     * @param phone    telefono
     */
    public Guest(String id, String fullName, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }

    /**
     * Devuelve el identificador del huesped.
     *
     * @return identificador unico
     */
    public String getId() {
        return id;
    }

    /**
     * Asigna el identificador del huesped.
     *
     * @param id identificador unico
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Devuelve el nombre completo del huesped.
     *
     * @return nombre completo
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Asigna el nombre completo del huesped.
     *
     * @param fullName nombre completo
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Devuelve el correo electronico del huesped.
     *
     * @return correo electronico
     */
    public String getEmail() {
        return email;
    }

    /**
     * Asigna el correo electronico del huesped.
     *
     * @param email correo electronico
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Devuelve el numero de telefono del huesped.
     *
     * @return telefono
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Asigna el numero de telefono del huesped.
     *
     * @param phone telefono
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Compara este huesped con otro objeto para determinar si son iguales.
     * 
     * Dos huespedes se consideran iguales si tienen el mismo identificador.
     *
     * @param o objeto a comparar
     * @return true si representan el mismo huesped, false en caso contrario
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Guest))
            return false;
        Guest guest = (Guest) o;
        return Objects.equals(id, guest.id);
    }

    /**
     * Devuelve el codigo hash del huesped.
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
