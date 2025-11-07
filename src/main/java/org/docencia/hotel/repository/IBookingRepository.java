package org.docencia.hotel.repository;

import org.docencia.hotel.model.Booking;

import java.util.Set;

public interface IBookingRepository {
    boolean exists(String id);

    Booking findById(String id);

    Set<Booking> findAll();

    Booking save(Booking booking);

    boolean deleteById(String id);

    Set<Booking> findByRoomIdAndDateRange(String roomId, String startDate, String endDate);
}
