package org.example.dao.impl;

import org.example.dao.RoomDAO;
import org.example.model.entity.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RoomDAOImpl extends GenericDAOImpl<Room, Integer> implements RoomDAO {

    @Override
    protected Room mapRow(ResultSet rs) throws SQLException {
        return new Room(
                rs.getInt("id"),
                rs.getInt("number"),
                Room.RoomType.valueOf(rs.getString("type")),
                rs.getInt("capacity"),
                Room.RoomStatus.valueOf(rs.getString("status")),
                rs.getBoolean("isActive"),
                rs.getDate("createdAt").toLocalDate(),
                rs.getDouble("pricesPerNight")
        );
    }

    @Override
    protected String getInsertSQL() {
        return "INSERT INTO \"room\" (number, type, capacity, status, \"isActive\", \"createdAt\", \"pricesPerNight\") VALUES (?,?,?,?,?,?,?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE \"room\" SET number=?, type=?, capacity=?, status=?, \"isActive\"=?, \"pricesPerNight\"=? WHERE id=?";
    }

    @Override
    protected String getDeleteSQL() {
        return "DELETE FROM \"room\" WHERE id=?";
    }

    @Override
    protected String getFindByIdSQL() {
        return "SELECT * FROM \"room\" WHERE id=?";
    }

    @Override
    protected String getFindAllSQL() {
        return "SELECT * FROM \"room\" ORDER BY number ASC";
    }

    @Override
    protected void setInsertParams(PreparedStatement ps, Room r) throws SQLException {
        ps.setInt(1, r.getNumber());
        ps.setString(2, r.getType().name());
        ps.setInt(3, r.getCapacity());
        ps.setString(4, r.getStatus().name());
        ps.setBoolean(5, r.isActive());
        ps.setDate(6, Date.valueOf(r.getCreatedAt()));
        ps.setDouble(7, r.getPricesPerNight());
    }

    @Override
    protected void setUpdateParams(PreparedStatement ps, Room r) throws SQLException {
        ps.setInt(1, r.getNumber());
        ps.setString(2, r.getType().name());
        ps.setInt(3, r.getCapacity());
        ps.setString(4, r.getStatus().name());
        ps.setBoolean(5, r.isActive());
        ps.setDouble(6, r.getPricesPerNight());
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

    @Override
    public Room save(Room entity) {
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(getInsertSQL(), Statement.RETURN_GENERATED_KEYS)) {
            setInsertParams(ps, entity);
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // --- Implementación de métodos específicos de la interfaz RoomDAO ---

    @Override
    public Optional<Room> findByRoomNumber(int roomNumber) {
        String sql = "SELECT * FROM \"room\" WHERE number = ?";
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomNumber);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar habitación por número: " + roomNumber, e);
        }
    }

    @Override
    public boolean existsByRoomNumber(int roomNumber) {
        String sql = "SELECT COUNT(*) FROM \"room\" WHERE number = ?";
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomNumber);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar existencia de habitación: " + roomNumber, e);
        }
    }

    @Override
    public List<Room> findAvailable() {
        // Solo listamos habitaciones que están marcadas como AVAILABLE y que están ACTIVAS (no eliminadas lógicamente)
        String sql = "SELECT * FROM \"room\" WHERE status = 'AVAILABLE' AND \"isActive\" = true ORDER BY number ASC";
        List<Room> rooms = new ArrayList<>();
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rooms.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar habitaciones disponibles", e);
        }
        return rooms;
    }

}