package org.example.dao;

import org.example.model.entity.Reservation;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface ReservationDAO extends GenericDAO<Reservation, Integer> {

    List<Reservation> findActiveReservations();

    List<Reservation> findByRoomId(int roomId);

    boolean hasOverlappingReservation(int roomId, LocalDate checkIn, LocalDate checkOut, int excludeId);

    java.util.Optional<Reservation> findActiveByRoomId(int roomId);

    void saveWithTransaction(Reservation reservation) throws SQLException;

    void checkOutWithTransaction(int reservationId);
}