package org.docencia.hotel.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias para la clase {@link Hotel}.
 */
public class HotelTest {
    @Test
    void testConstructorConParametros() {
        Hotel hotel = new Hotel("H001", "Gran Hotel", "Av. Principal 123");

        assertEquals("H001", hotel.getId());
        assertEquals("Gran Hotel", hotel.getName());
        assertEquals("Av. Principal 123", hotel.getAddress());
    }

    @Test
    void testConstructorVacio() {
        Hotel hotel = new Hotel();
        assertNull(hotel.getId());
        assertNull(hotel.getName());
        assertNull(hotel.getAddress());
    }

    @Test
    void testSettersYGetters() {
        Hotel hotel = new Hotel();
        hotel.setId("H002");
        hotel.setName("Hotel Central");
        hotel.setAddress("Calle 45 #12-34");

        assertEquals("H002", hotel.getId());
        assertEquals("Hotel Central", hotel.getName());
        assertEquals("Calle 45 #12-34", hotel.getAddress());
    }

    @Test
    void testEqualsMismoObjeto() {
        Hotel hotel = new Hotel("H001", "Gran Hotel", "Av. Principal 123");
        assertTrue(hotel.equals(hotel));
    }

    @Test
    void testEqualsObjetosIguales() {
        Hotel h1 = new Hotel("H001", "Gran Hotel", "Av. Principal 123");
        Hotel h2 = new Hotel("H001", "Gran Hotel", "Otra dirección");

        assertEquals(h1, h2);
    }

    @Test
    void testEqualsObjetosDiferentes() {
        Hotel h1 = new Hotel("H001", "Gran Hotel", "Av. Principal 123");
        Hotel h2 = new Hotel("H002", "Hotel Central", "Otra dirección");

        assertNotEquals(h1, h2);
    }

    @Test
    void testEqualsConObjetoNoHotel() {
        Hotel h1 = new Hotel("H001", "Gran Hotel", "Av. Principal 123");
        assertNotEquals(h1, "No es un hotel");
    }

    @Test
    void testHashCodeIguales() {
        Hotel h1 = new Hotel("H001", "Gran Hotel", "Av. Principal 123");
        Hotel h2 = new Hotel("H001", "Otro", "Otra dirección");

        assertEquals(h1.hashCode(), h2.hashCode());
    }

    @Test
    void testHashCodeDiferentes() {
        Hotel h1 = new Hotel("H001", "Gran Hotel", "Av. Principal 123");
        Hotel h2 = new Hotel("H002", "Gran Hotel", "Av. Principal 123");

        assertNotEquals(h1.hashCode(), h2.hashCode());
    }

    @Test
    void testToStringContieneDatos() {
        Hotel hotel = new Hotel("H003", "Hotel del Lago", "Zona Turística 9");
        String result = hotel.toString();

        assertTrue(result.contains("H003"));
        assertTrue(result.contains("Hotel del Lago"));
        assertTrue(result.contains("Zona Turística 9"));
    }
}
