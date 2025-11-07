package org.docencia.hotel.persistence.jpa;

import java.util.HashSet;
import java.util.Set;

import org.docencia.hotel.model.Room;
import org.docencia.hotel.repository.IRoomRepository;
import org.docencia.hotel.repository.jpa.IRoomJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class RoomJpaRepository implements IRoomRepository {

    private final IRoomJpaRepository repository;

    public RoomJpaRepository(IRoomJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean exists(String id) {
        return repository.existsById(id);
    }

    @Override
    public Room findById(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Set<Room> findAll() {
        return new HashSet<>(repository.findAll());
    }

    @Override
    public Room save(Room hotel) {
        return repository.save(hotel);
    }

    @Override
    public boolean deleteById(String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Set<Room> findByHotelId(String hotelId) {
        return new HashSet<>(repository.findByHotelId(hotelId));
    }
}
