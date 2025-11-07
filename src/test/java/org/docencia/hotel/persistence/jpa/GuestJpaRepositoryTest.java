package org.docencia.hotel.persistence.jpa;

import org.docencia.hotel.model.Guest;
import org.docencia.hotel.repository.jpa.IGuestJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import java.util.UUID;

@SpringBootTest
@ActiveProfiles("test")
class GuestJpaRepositoryTest {

    @Autowired
    private IGuestJpaRepository guestRepository;

    private Guest baseGuest;

    @BeforeEach
    @Transactional
    void setUp() {
        Guest g = new Guest();
        g.setId(UUID.randomUUID().toString());
        g.setFullName("Juan Pérez");
        g.setEmail("juan@example.com");
        g.setPhone("600123456");

        baseGuest = guestRepository.save(g);

        assertThat(baseGuest.getId()).isNotNull();
    }

    @Test
    @Transactional
    void createAndFindByIdTest() {
        String id = baseGuest.getId();

        Guest found = guestRepository.findById(id).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getFullName()).isEqualTo("Juan Pérez");
        assertThat(found.getEmail()).isEqualTo("juan@example.com");
    }

    @Test
    @Transactional
    void updateGuestPhoneTest() {
        String id = baseGuest.getId();

        baseGuest.setPhone("666777888");
        Guest updated = guestRepository.save(baseGuest);

        assertThat(updated.getPhone()).isEqualTo("666777888");

        Guest reread = guestRepository.findById(id).orElse(null);
        assertThat(reread.getPhone()).isEqualTo("666777888");
    }

    @Test
    @Transactional
    void findAllGuestsTest() {
        Set<Guest> allGuests = Set.copyOf(guestRepository.findAll());

        assertThat(allGuests).isNotEmpty();
        assertThat(allGuests.stream().anyMatch(g -> g.getId().equals(baseGuest.getId()))).isTrue();
    }

    @Test
    @Transactional
    void deleteGuestTest() {
        String id = baseGuest.getId();

        guestRepository.deleteById(id);

        boolean exists = guestRepository.existsById(id);
        assertThat(exists).isFalse();

        Guest deleted = guestRepository.findById(id).orElse(null);
        assertThat(deleted).isNull();
    }
}
