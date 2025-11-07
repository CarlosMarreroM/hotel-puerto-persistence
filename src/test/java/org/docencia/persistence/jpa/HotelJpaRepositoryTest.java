package org.docencia.persistence.jpa;

import org.docencia.hotel.model.Hotel;
import org.docencia.hotel.repository.IHotelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import jakarta.transaction.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = org.docencia.hotel.HotelApplication.class)
@ActiveProfiles("test")
class HotelJpaRepositoryTest {

    @Autowired
    private IHotelRepository hotelRepository;

    private Hotel baseHotel;

    @BeforeEach
    @Transactional
    void setup() {
        Hotel h = new Hotel("1", "Hotel Playa", "Calle Mar");
        baseHotel = hotelRepository.save(h);
        assertThat(baseHotel.getId()).isNotNull();
    }

    @Test
    @Transactional
    void createReadTest() {
        String id = baseHotel.getId();
        Hotel found = hotelRepository.findById(id);
        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Hotel Playa");
    }

    @Test
    @Transactional
    void updateHotelNameTest() {
        baseHotel.setName("Hotel Montaña");
        Hotel updated = hotelRepository.save(baseHotel);

        assertThat(updated.getName()).isEqualTo("Hotel Montaña");
    }

    @Test
    @Transactional
    void deleteHotelTest() {
        String id = baseHotel.getId();
        boolean deleted = hotelRepository.deleteById(id);

        assertThat(deleted).isTrue();
        assertThat(hotelRepository.exists(id)).isFalse();
    }
}
