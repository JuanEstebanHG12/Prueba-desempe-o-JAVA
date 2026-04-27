package org.example.dao;


import org.example.model.entity.Room;
import java.util.List;
import java.util.Optional;

/**
 * Specific DAO for Room entity.
 */
public interface RoomDAO extends GenericDAO<Room, Integer> {

    Optional<Room> findByRoomNumber(int roomNumber);

    boolean existsByRoomNumber(int roomNumber);

    List<Room> findAvailable();
}
