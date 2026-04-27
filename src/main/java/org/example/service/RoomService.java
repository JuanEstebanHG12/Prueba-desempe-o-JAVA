package org.example.service;

import org.example.dao.RoomDAO;
import org.example.model.entity.Room;
import org.example.view.BaseView;

import java.util.List;
import java.util.Optional;

public class RoomService extends BaseView {

    private final RoomDAO roomDAO;

    public RoomService(RoomDAO roomDAO) {
        this.roomDAO = roomDAO;
    }

    public void registerRoom(Room room) {
        if (roomDAO.existsByRoomNumber(room.getNumber())) {
            throw new RuntimeException("The rooms exists");
        }
        roomDAO.save(room);
        info("Habitación registrada: " + room.getNumber());
    }

    public void updateRoom(Room room) {
        roomDAO.update(room);
        info("Habitación actualizada: " + room.getNumber());
    }

    public List<Room> getAllRooms() {
        return roomDAO.findAll();
    }

    public List<Room> getAvailableRooms() {
        return roomDAO.findAvailable();
    }

    public Optional<Room> findById(int id) {
        return roomDAO.findById(id);
    }

    public Optional<Room> findByRoomNumber(int number) {
        return roomDAO.findByRoomNumber(number);
    }
}