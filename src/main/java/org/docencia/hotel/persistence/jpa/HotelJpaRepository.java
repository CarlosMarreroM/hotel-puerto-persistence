package org.docencia.hotel.persistence.jpa;

import java.util.HashSet;
import java.util.Set;

import org.docencia.hotel.model.Hotel;
import org.docencia.hotel.repository.IHotelRepository;
import org.docencia.hotel.repository.jpa.IHotelJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class HotelJpaRepository implements IHotelRepository{

    private final IHotelJpaRepository repository;

    public HotelJpaRepository(IHotelJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean exists(String id) {
        return repository.existsById(id);
    }

    @Override
    public Hotel findById(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Set<Hotel> findAll() {
        return new HashSet<>(repository.findAll());
    }

    @Override
    public Hotel save(Hotel hotel) {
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
}
