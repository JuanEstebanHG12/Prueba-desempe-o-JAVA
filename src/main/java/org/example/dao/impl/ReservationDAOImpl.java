package org.example.dao.impl;

import org.example.dao.ReservationDAO;
import org.example.model.entity.Reservation;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReservationDAOImpl extends GenericDAOImpl<Reservation, Integer> implements ReservationDAO {

    @Override
    protected Reservation mapRow(ResultSet rs) throws SQLException {
        Reservation r = new Reservation(
                rs.getInt("id"),
                rs.getDate("checkin").toLocalDate(),
                rs.getDate("checkout").toLocalDate(),
                rs.getInt("id_guest"),
                rs.getInt("id_room"),
                rs.getBoolean("status"),
                rs.getDouble("totalPrice")
        );
        try {
            r.setRoomNumber(String.valueOf(rs.getInt("number")));
        } catch (SQLException ignored) {
        }
        try {
            r.setGuestName(rs.getString("name"));
        } catch (SQLException ignored) {
        }
        return r;
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO \"reservation\" (checkin, checkout, id_guest, id_room, status, \"totalPrice\") VALUES (?,?,?,?,?,?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE \"reservation\" SET checkin=?, checkout=?, id_guest=?, id_room=?, status=?, \"totalPrice\"=? WHERE id=?";
    }

    @Override
    protected String getDeleteSQL() {
        return "DELETE FROM \"reservation\" WHERE id=?";
    }

    @Override
    protected String getFindByIdSQL() {
        return """
                SELECT r.*, ro.number, g.name
                FROM "reservation" r
                JOIN "room" ro ON r.id_room = ro.id
                JOIN "guest" g ON r.id_guest = g.id
                WHERE r.id=?
                """;
    }

    @Override
    protected String getFindAllSQL() {
        return """
                SELECT r.*, ro.number, g.name
                FROM "reservation" r
                JOIN "room" ro ON r.id_room = ro.id
                JOIN "guest" g ON r.id_guest = g.id
                ORDER BY r.checkin DESC
                """;
    }

    @Override
    protected void setInsertParams(PreparedStatement ps, Reservation r) throws SQLException {
        ps.setDate(1, Date.valueOf(r.getCheckIn()));
        ps.setDate(2, Date.valueOf(r.getCheckOut()));
        ps.setInt(3, r.getIdGuest());
        ps.setInt(4, r.getIdRoom());
        ps.setBoolean(5, r.isStatus());
        ps.setDouble(6, r.getTotalPrice());
    }

    @Override
    protected void setUpdateParams(PreparedStatement ps, Reservation r) throws SQLException {
        ps.setDate(1, Date.valueOf(r.getCheckIn()));
        ps.setDate(2, Date.valueOf(r.getCheckOut()));
        ps.setInt(3, r.getIdGuest());
        ps.setInt(4, r.getIdRoom());
        ps.setBoolean(5, r.isStatus());
        ps.setDouble(6, r.getTotalPrice());
        ps.setInt(7, r.getId());
    }

    @Override
    protected void setDeleteParam(PreparedStatement ps, Integer id) throws SQLException {
        ps.setInt(1, id);
    }

    @Override
    protected void setFindByIdParam(PreparedStatement ps, Integer id) throws SQLException {
        ps.setInt(1, id);
    }

    // --- Métodos Completados ---

    @Override
    public List<Reservation> findActiveReservations() {
        String sql = """
                SELECT r.*, ro.number, g.name
                FROM "reservation" r
                JOIN "room" ro ON r.id_room = ro.id
                JOIN "guest" g ON r.id_guest = g.id
                WHERE r.status = true
                ORDER BY r.checkin
                """;
        List<Reservation> list = new ArrayList<>();
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Error en findActiveReservations", e);
        }
        return list;
    }

    @Override
    public List<Reservation> findByRoomId(int roomId) {
        String sql = """
                SELECT r.*, ro.number, g.name
                FROM "reservation" r
                JOIN "room" ro ON r.id_room = ro.id
                JOIN "guest" g ON r.id_guest = g.id
                WHERE r.id_room = ?
                ORDER BY r.checkin DESC
                """;
        List<Reservation> list = new ArrayList<>();
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error en findByRoomId", e);
        }
        return list;
    }

    @Override
    public boolean hasOverlappingReservation(int roomId, LocalDate checkIn, LocalDate checkOut, int excludeId) {
        String sql = """
                SELECT COUNT(*) FROM "reservation"
                WHERE id_room = ? AND id != ? AND status = true
                AND checkin < ? AND checkout > ?
                """;

        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roomId);
            ps.setInt(2, excludeId);
            ps.setDate(3, Date.valueOf(checkOut));
            ps.setDate(4, Date.valueOf(checkIn));

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error validando fechas: " + e.getMessage(), e);
        }
    }

    @Override
    public Optional<Reservation> findActiveByRoomId(int roomId) {
        String sql = """
                SELECT r.*, ro.number, g.name
                FROM "reservation" r
                JOIN "room" ro ON r.id_room = ro.id
                JOIN "guest" g ON r.id_guest = g.id
                WHERE r.id_room = ? AND r.status = true
                LIMIT 1
                """;

        // La conexión y el statement se cierran solos al final del bloque
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, roomId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar reserva activa: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public void saveWithTransaction(Reservation reservation) throws SQLException {
        // La conexión se abre y se cierra automáticamente
        try (Connection conn = cm.getConnection()) {
            try {
                conn.setAutoCommit(false);

                // El PreparedStatement se cierra automáticamente al salir de su bloque
                try (PreparedStatement psIns = conn.prepareStatement(getInsertSQL())) {
                    setInsertParams(psIns, reservation);
                    psIns.executeUpdate();
                }

                try (PreparedStatement psUpd = conn.prepareStatement(
                        "UPDATE \"room\" SET status='OCCUPIED' WHERE id=?")) {
                    psUpd.setInt(1, reservation.getIdRoom());
                    psUpd.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw new RuntimeException("Transacción fallida, se realizó rollback: " + e.getMessage(), e);
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    @Override
    public void checkOutWithTransaction(int reservationId) {
        // La conexión se abre aquí y se cerrará sola al final
        try (Connection conn = cm.getConnection()) {
            try {
                // Iniciamos la transacción
                conn.setAutoCommit(false);

                int roomId = -1;

                // 1. Obtener el ID de la habitación antes de cerrar (Try-with-resources para Statement y RS)
                String selectSql = "SELECT id_room FROM \"reservation\" WHERE id=?";
                try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                    ps.setInt(1, reservationId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new RuntimeException("Error: No se encontró la reserva con ID: " + reservationId);
                        }
                        roomId = rs.getInt("id_room");
                    }
                }

                // 2. Cerrar reserva (status = false)
                String updateResSql = "UPDATE \"reservation\" SET status=false WHERE id=?";
                try (PreparedStatement ps = conn.prepareStatement(updateResSql)) {
                    ps.setInt(1, reservationId);
                    ps.executeUpdate();
                }

                // 3. Liberar habitación (status = 'AVAILABLE')
                String updateRoomSql = "UPDATE \"room\" SET status='AVAILABLE' WHERE id=?";
                try (PreparedStatement ps = conn.prepareStatement(updateRoomSql)) {
                    ps.setInt(1, roomId);
                    ps.executeUpdate();
                }

                // Si todo salió bien, guardamos los cambios
                conn.commit();

            } catch (SQLException e) {
                // Si algo falla en cualquier paso, deshacemos todo
                conn.rollback();
                throw new RuntimeException("Error en la transacción de Check-out: " + e.getMessage(), e);
            } finally {
                // Devolvemos la conexión a su estado normal antes de cerrarse
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            // Error al obtener la conexión o cerrarla
            throw new RuntimeException("Error de conexión a la base de datos: " + e.getMessage(), e);
        }
    }
}