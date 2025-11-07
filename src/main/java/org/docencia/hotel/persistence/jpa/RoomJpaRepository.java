package org.docencia.hotel.persistence.jpa;

import java.util.HashSet;
import java.util.Set;

import org.docencia.hotel.model.Hotel;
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

    
}
