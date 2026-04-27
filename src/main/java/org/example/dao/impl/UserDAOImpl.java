package org.example.dao.impl;

import org.example.dao.UserDAO;
import org.example.model.entity.User;

import java.sql.*;
import java.util.List;
import java.util.Optional;

public class UserDAOImpl extends GenericDAOImpl<User, Integer> implements UserDAO {

    private static final String INSERT = "INSERT INTO \"user\" (name, email, password, role) VALUES (?, ?, ?, ?)";
    private static final String FINDLOGIN = "SELECT * FROM \"user\" WHERE email = ? and password = ? VALUES (?, ?)";


    @Override
    protected User mapRow(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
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
    public boolean findByEmailAndPassword(String email, String password) {
        try (Connection conn = cm.getConnection();
        PreparedStatement ps = conn.prepareStatement(FINDLOGIN)) {
            ps.setString(1,email);
            ps.setString(2,password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void setInsertParams(PreparedStatement ps, User entity) throws SQLException {
        ps.setString(1, entity.getName().trim().toLowerCase());
        ps.setString(2, entity.getEmail().trim().toLowerCase());
        //String hashedPassword = BCrypt.hashpw(entity.getPassword(), BCrypt.gensalt(12));
        ps.setString(3, entity.getPassword().trim());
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
