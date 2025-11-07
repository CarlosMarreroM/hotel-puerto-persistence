package org.docencia.hotel.persistence.jpa;

import org.docencia.hotel.model.Booking;
import org.docencia.hotel.repository.IBookingRepository;
import org.docencia.hotel.repository.jpa.IBookingJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.Set;

@Repository
public class BookingJpaRepository implements IBookingRepository {

    private final IBookingJpaRepository repository;

    public BookingJpaRepository(IBookingJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean exists(String id) {
        return repository.existsById(id);
    }

    @Override
    public Booking findById(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Set<Booking> findAll() {
        return new HashSet<>(repository.findAll());
    }

    @Override
    public Booking save(Booking booking) {
        return repository.save(booking);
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
    public Set<Booking> findByRoomIdAndDateRange(String roomId, String startDate, String endDate) {
        return new HashSet<>(repository.findByRoomIdAndDateRange(roomId, startDate, endDate));
    }
}
