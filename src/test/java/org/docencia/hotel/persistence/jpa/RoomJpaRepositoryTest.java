package org.docencia.hotel.persistence.jpa;

import org.docencia.hotel.model.Hotel;
import org.docencia.hotel.model.Room;
import org.docencia.hotel.repository.jpa.IHotelJpaRepository;
import org.docencia.hotel.repository.jpa.IRoomJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class RoomJpaRepositoryTest {

    @Autowired
    private IRoomJpaRepository roomRepository;

    @Autowired
    private IHotelJpaRepository hotelRepository;

    private Hotel baseHotel;
    private Room baseRoom;

    @BeforeEach
    @Transactional
    void setup() {
        // Crear un hotel base
        Hotel h = new Hotel();
        h.setId("H001");
        h.setName("Hotel Central");
        h.setAddress("Calle Principal 123");
        baseHotel = hotelRepository.save(h);

        // Crear una habitación base asociada
        Room r = new Room("101", "Single", 75.5);
        r.setId("R001");
        r.setHotel(baseHotel);
        baseRoom = roomRepository.save(r);

        assertThat(baseHotel.getId()).isNotNull();
        assertThat(baseRoom.getId()).isNotNull();
    }

    @Test
    @Transactional
    void createAndReadRoomTest() {
        Room loaded = roomRepository.findById("R001").orElse(null);
        assertThat(loaded).isNotNull();
        assertThat(loaded.getRoomNumber()).isEqualTo("101");
        assertThat(loaded.getHotel().getId()).isEqualTo(baseHotel.getId());
    }

    @Test
    @Transactional
    void updateRoomPriceTest() {
        Room room = roomRepository.findById("R001").orElseThrow();
        room.setPrice(90.0);
        Room updated = roomRepository.save(room);

        assertThat(updated.getPrice()).isEqualTo(90.0);

        Room reread = roomRepository.findById("R001").orElseThrow();
        assertThat(reread.getPrice()).isEqualTo(90.0);
    }

    @Test
    @Transactional
    void findRoomsByHotelTest() {
        // Crear otra habitación en el mismo hotel
        Room extra = new Room("102", "Double", 120.0);
        extra.setId("R002");
        extra.setHotel(baseHotel);
        roomRepository.save(extra);

        Set<Room> rooms = new RoomJpaRepository(roomRepository).findByHotelId(baseHotel.getId());
        assertThat(rooms).hasSizeGreaterThanOrEqualTo(2);
        assertThat(rooms).extracting(Room::getHotel)
                .allMatch(h -> h.getId().equals(baseHotel.getId()));
    }

    @Test
    @Transactional
    void deleteRoomTest() {
        boolean deleted = new RoomJpaRepository(roomRepository).deleteById("R001");
        assertThat(deleted).isTrue();
        assertThat(roomRepository.findById("R001")).isEmpty();
    }

    @Test
    @Transactional
    void existsRoomTest() {
        boolean exists = new RoomJpaRepository(roomRepository).exists("R001");
        assertThat(exists).isTrue();
    }
}
