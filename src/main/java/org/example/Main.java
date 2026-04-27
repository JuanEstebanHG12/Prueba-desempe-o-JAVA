package org.example;

import org.example.dao.UserDAO;
import org.example.dao.impl.UserDAOImpl;
import org.example.db.ConnectionManager;
import org.example.model.entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Optional;

import static jdk.vm.ci.hotspot.HotSpotCompilationRequestResult.success;


public class Main {
    public static void main(String[] args) throws SQLException {
        User u = new User("test", "test@gmail.com", "12345", User.Role.ADMIN);
        UserDAOImpl userDAO = new UserDAOImpl();
        System.out.println(userDAO.save(u));


//        ConnectionManager cm = ConnectionManager.getInstance();
//        try (Connection conn = cm.getConnection();
//             PreparedStatement ps = conn.prepareStatement("INSERT INTO \"user\" (name, email, password, role) VALUES (?, ?, ?, ?)")) {
//            ps.setString(1,"Juan");
//            ps.setString(2,"Juan@test.com");
//            ps.setString(3,"12345");
//            ps.setString(4, String.valueOf(User.Role.ADMIN));
//            ps.execute();
//        }
    }

    }
}