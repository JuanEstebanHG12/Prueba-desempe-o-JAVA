package org.example.dao.impl;

import org.example.dao.GuestDAO;
import org.example.model.entity.Guest;

import java.sql.*;
import java.util.Optional;

public class GuestDAOImpl extends GenericDAOImpl<Guest, Integer> implements GuestDAO {

    @Override
    protected Guest mapRow(ResultSet rs) throws SQLException {
        // Extraemos los datos de Person y Guest desde el ResultSet
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String email = rs.getString("email");
        String document = rs.getString("document");
        boolean isActive = rs.getBoolean("isActive");

        // Creamos el objeto usando el constructor de Guest
        // Nota: Asegúrate de tener un constructor en Guest que reciba el ID o añadir un setter.
        Guest guest = new Guest(name, email, isActive, document);
        // Si Person tiene el campo id como private, necesitas el setter en la clase abstracta
        // guest.setId(id);

        return guest;
    }

    @Override
    public Guest save(Guest entity) {
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(getInsertSQL(), Statement.RETURN_GENERATED_KEYS)) {
            setInsertParams(ps, entity);
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected String getInsertSQL() {
        // Ajustado a las columnas: name, email (de Person) y document, isActive (de Guest)
        return "INSERT INTO \"guest\" (name, email, document, \"IsActive\") VALUES (?,?,?,?)";
    }

    @Override
    protected String getUpdateSQL() {
        return "UPDATE \"guest\" SET name=?, email=?, document=?, \"IsActive\"=? WHERE id=?";
    }

    @Override
    protected String getDeleteSQL() {
        return "DELETE FROM \"guest\" WHERE id=?";
    }

    @Override
    protected String getFindByIdSQL() {
        return "SELECT * FROM \"guest\" WHERE id=?";
    }

    @Override
    protected String getFindAllSQL() {
        return "SELECT * FROM \"guest\" ORDER BY name ASC";
    }

    @Override
    protected void setInsertParams(PreparedStatement ps, Guest g) throws SQLException {
        ps.setString(1, g.getName()); // Viene de Person
        ps.setString(2, g.getEmail()); // Viene de Person
        ps.setString(3, g.getDocument()); // Usando el nombre exacto de tu atributo
        ps.setBoolean(4, g.isActive());
    }

    @Override
    protected void setUpdateParams(PreparedStatement ps, Guest g) throws SQLException {
        ps.setString(1, g.getName());
        ps.setString(2, g.getEmail());
        ps.setString(3, g.getDocument());
        ps.setBoolean(4, g.isActive());
        ps.setInt(5, g.getId()); // Viene de Person
    }

    @Override
    protected void setDeleteParam(PreparedStatement ps, Integer id) throws SQLException {
        ps.setInt(1, id);
    }

    @Override
    protected void setFindByIdParam(PreparedStatement ps, Integer id) throws SQLException {
        ps.setInt(1, id);
    }

    // --- Métodos de la Interfaz GuestDAO ---

    @Override
    public Optional<Guest> findByDocumentNumber(String documentNumber) {
        String sql = "SELECT * FROM \"guest\" WHERE document = ?";
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, documentNumber);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar huésped por documento", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        String sql = "SELECT COUNT(*) FROM \"guest\" WHERE document = ?";
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, documentNumber);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar existencia de documento", e);
        }
    }
}