package org.docencia.hotel.persistence.jpa;

import java.util.HashSet;
import java.util.Set;

import org.docencia.hotel.model.Guest;
import org.docencia.hotel.repository.IGuestRepository;
import org.docencia.hotel.repository.jpa.IGuestJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class GuestJpaRepository implements IGuestRepository {

    private final IGuestJpaRepository repository;

    public GuestJpaRepository(IGuestJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean exists(String id) {
        return repository.existsById(id);
    }

    @Override
    public Guest findById(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Set<Guest> findAll() {
        return new HashSet<>(repository.findAll());
    }

    @Override
    public Guest save(Guest guest) {
        return repository.save(guest);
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
