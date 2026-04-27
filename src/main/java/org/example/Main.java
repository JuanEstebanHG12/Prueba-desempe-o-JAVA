package org.example;

import org.example.dao.UserDAO;
import org.example.dao.impl.UserDAOImpl;
import org.example.db.ConnectionManager;
import org.example.model.entity.User;
import org.example.view.BaseView;
import org.example.view.ViewImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Optional;

public class Main extends BaseView {
    public static void main(String[] args) throws SQLException {

        new Main().start();

    }

    private void start() {

        UserDAOImpl userDAO = new UserDAOImpl();

        ViewImpl view = new ViewImpl();
        User userLogged = view.login(userDAO);

        if (userLogged == null) {
            info("Sesión cancelada. Hasta luego.");
            return;
        }
    }

}