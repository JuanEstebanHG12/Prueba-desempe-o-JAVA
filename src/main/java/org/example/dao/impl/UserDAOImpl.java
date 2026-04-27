package org.example.dao.impl;

import org.example.dao.UserDAO;
import org.example.model.entity.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;
import java.util.List;
import java.util.Optional;

public class UserDAOImpl extends GenericDAOImpl<User, Integer> implements UserDAO {

    private static final String INSERT = "INSERT INTO \"user\" (name, email, password, role) VALUES (?, ?, ?, ?)";
    private static final String FINDLOGIN = "SELECT * FROM \"user\" WHERE email = ?";


    @Override
    protected User mapRow(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password"),
                User.Role.valueOf(rs.getString("role"))
        );
    }

    protected String findLoginSQL() {
        return FINDLOGIN;
    }


    @Override
    protected String getInsertSQL() {
        return INSERT;
    }

    @Override
    protected String getUpdateSQL() {
        return "";
    }

    @Override
    protected String getDeleteSQL() {
        return "";
    }

    @Override
    protected String getFindByIdSQL() {
        return "";
    }

    @Override
    protected String getFindAllSQL() {
        return "";
    }

    @Override
    public Optional<User> findByEmail(String email) {
        try (Connection conn = cm.getConnection();
        PreparedStatement ps = conn.prepareStatement(FINDLOGIN)) {
            ps.setString(1,email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void setInsertParams(PreparedStatement ps, User entity) throws SQLException {
        ps.setString(1, entity.getName().trim().toLowerCase());
        ps.setString(2, entity.getEmail().trim().toLowerCase());
        String hashedPassword = BCrypt.hashpw(entity.getPassword().trim(), BCrypt.gensalt(12));
        ps.setString(3, hashedPassword);
        ps.setString(4, String.valueOf(entity.getRole()));
    }

    @Override
    protected void setUpdateParams(PreparedStatement ps, User entity) throws SQLException {

    }

    @Override
    protected void setDeleteParam(PreparedStatement ps, Integer integer) throws SQLException {

    }

    @Override
    protected void setFindByIdParam(PreparedStatement ps, Integer integer) throws SQLException {

    }

    @Override
    public User save(User entity) {
        try (Connection conn = cm.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            setInsertParams(ps, entity);
            ps.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<User> findById(Integer integer) {
        return super.findById(integer);
    }

    @Override
    public List<User> findAll() {
        return super.findAll();
    }

    @Override
    public boolean update(User entity) {
        return super.update(entity);
    }

    @Override
    public boolean deleteById(Integer integer) {
        return super.deleteById(integer);
    }
}
