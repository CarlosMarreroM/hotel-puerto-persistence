package org.docencia.hotel.repository.jpa;

import org.docencia.hotel.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IBookingJpaRepository extends JpaRepository<Booking, String> {
    @Query("SELECT b FROM Booking b WHERE b.room.id = :roomId " +
           "AND b.fechaSalida > :startDate AND b.fechaEntrada < :endDate")
    List<Booking> findByRoomIdAndDateRange(
        @Param("roomId") String roomId, 
        @Param("startDate") String startDate, 
        @Param("endDate") String endDate
    );
}
