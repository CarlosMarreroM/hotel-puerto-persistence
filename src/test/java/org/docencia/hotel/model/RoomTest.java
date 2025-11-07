package org.docencia.hotel.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Room.
 */
public class RoomTest {

    @Test
    void testConstructorConParametros() {
        Room room = new Room("101", "Suite", 200.0);

        assertEquals("101", room.getRoomNumber());
        assertEquals("Suite", room.getType());
        assertEquals(200.0, room.getPrice());
    }

    @Test
    void testSettersYGetters() {
        Hotel hotel = new Hotel("H001", "Hotel Central", "Calle 45");
        Room room = new Room();

        room.setId("R001");
        room.setRoomNumber("102");
        room.setType("Doble");
        room.setPrice(150.0);
        room.setHotel(hotel);

        assertEquals("R001", room.getId());
        assertEquals("102", room.getRoomNumber());
        assertEquals("Doble", room.getType());
        assertEquals(150.0, room.getPrice());
        assertEquals(hotel, room.getHotel());
    }

    @Test
    void testEqualsMismoObjeto() {
        Room room = new Room();
        room.setId("R001");
        assertTrue(room.equals(room));
    }

    @Test
    void testEqualsObjetosIguales() {
        Room r1 = new Room();
        r1.setId("R001");
        Room r2 = new Room();
        r2.setId("R001");

        assertEquals(r1, r2);
    }

    @Test
    void testEqualsObjetosDiferentes() {
        Room r1 = new Room();
        r1.setId("R001");
        Room r2 = new Room();
        r2.setId("R002");

        assertNotEquals(r1, r2);
    }

    @Test
    void testEqualsConObjetoNoRoom() {
        Room room = new Room();
        room.setId("R001");
        assertNotEquals(room, "no es una habitacion");
    }

    @Test
    void testHashCodeIguales() {
        Room r1 = new Room();
        r1.setId("R001");
        Room r2 = new Room();
        r2.setId("R001");

        assertEquals(r1.hashCode(), r2.hashCode());
    }

    @Test
    void testHashCodeDiferentes() {
        Room r1 = new Room();
        r1.setId("R001");
        Room r2 = new Room();
        r2.setId("R002");

        assertNotEquals(r1.hashCode(), r2.hashCode());
    }

    @Test
    void testConstructorVacio() {
        Room room = new Room();
        assertNull(room.getId());
        assertNull(room.getRoomNumber());
        assertNull(room.getType());
        assertEquals(0.0, room.getPrice());
        assertNull(room.getHotel());
    }
}
