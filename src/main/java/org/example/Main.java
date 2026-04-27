package org.example;

import org.example.controller.ReservationController;
import org.example.controller.RoomController;
import org.example.dao.RoomDAO;
import org.example.dao.UserDAO;
import org.example.dao.impl.RoomDAOImpl;
import org.example.dao.impl.UserDAOImpl;
import org.example.db.ConnectionManager;
import org.example.model.entity.User;
import org.example.service.RoomService;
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
        //DAO
        UserDAOImpl userDAO = new UserDAOImpl();
        RoomDAO roomDAO = new RoomDAOImpl();

        //Service
        RoomService roomService = new RoomService(roomDAO);

        //Controller
        ReservationController reservationController = new ReservationController();
        RoomController roomController = new RoomController(roomService);

        ViewImpl view = new ViewImpl();
        User userLogged = view.login(userDAO);

        if (userLogged == null) {
            info("Sesión cancelada. Hasta luego.");
            return;
        }

        // Main menu
        String[] menuOptions = {"Habitaciones", "Huéspedes", "Reservas", "Salir"};
        boolean running = true;
        while (running) {
            int choice = showOptionMenu(
                    "🏨 HotelNova | Usuario: " + userLogged.getName()
                            + " (" + userLogged.getRole() + ")",
                    menuOptions);
            switch (choice) {
                case 0 -> roomController.showMenu();
                case 1 -> System.out.println("guest");//guestController.showMenu();
                case 2 -> reservationController.showMenu();
                default -> {
                    info("Cierre de sesión: " + userLogged.getName());
                    running = false;
                }
            }
        }
        info("¡Gracias por usar HotelNova!");
    }
}
