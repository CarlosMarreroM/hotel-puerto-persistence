package org.docencia.hotel.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Guest.
 */
public class GuestTest {

    @Test
    void testConstructorConParametros() {
        Guest guest = new Guest("G001", "Juan Perez", "juan@example.com", "123456789");

        assertEquals("G001", guest.getId());
        assertEquals("Juan Perez", guest.getFullName());
        assertEquals("juan@example.com", guest.getEmail());
        assertEquals("123456789", guest.getPhone());
    }

    @Test
    void testSettersYGetters() {
        Guest guest = new Guest();

        guest.setId("G002");
        guest.setFullName("Maria Lopez");
        guest.setEmail("maria@example.com");
        guest.setPhone("987654321");

        assertEquals("G002", guest.getId());
        assertEquals("Maria Lopez", guest.getFullName());
        assertEquals("maria@example.com", guest.getEmail());
        assertEquals("987654321", guest.getPhone());
    }

    @Test
    void testEqualsMismoObjeto() {
        Guest guest = new Guest();
        guest.setId("G001");
        assertTrue(guest.equals(guest));
    }

    @Test
    void testEqualsObjetosIguales() {
        Guest g1 = new Guest();
        g1.setId("G001");
        Guest g2 = new Guest();
        g2.setId("G001");

        assertEquals(g1, g2);
    }

    @Test
    void testEqualsObjetosDiferentes() {
        Guest g1 = new Guest();
        g1.setId("G001");
        Guest g2 = new Guest();
        g2.setId("G002");

        assertNotEquals(g1, g2);
    }

    @Test
    void testEqualsConObjetoNoGuest() {
        Guest guest = new Guest();
        guest.setId("G001");
        assertNotEquals(guest, "no es un guest");
    }

    @Test
    void testHashCodeIguales() {
        Guest g1 = new Guest();
        g1.setId("G001");
        Guest g2 = new Guest();
        g2.setId("G001");

        assertEquals(g1.hashCode(), g2.hashCode());
    }

    @Test
    void testHashCodeDiferentes() {
        Guest g1 = new Guest();
        g1.setId("G001");
        Guest g2 = new Guest();
        g2.setId("G002");

        assertNotEquals(g1.hashCode(), g2.hashCode());
    }

    @Test
    void testConstructorVacio() {
        Guest guest = new Guest();
        assertNull(guest.getId());
        assertNull(guest.getFullName());
        assertNull(guest.getEmail());
        assertNull(guest.getPhone());
    }
}
