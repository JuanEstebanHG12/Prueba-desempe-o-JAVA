package org.example.controller;

import org.example.exception.BusinessException;
import org.example.model.entity.Room;
import org.example.service.RoomService;
import org.example.view.BaseView;

import java.time.LocalDate;
import java.util.List;

public class RoomController extends BaseView {

    private final RoomService roomService;
    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    public void showMenu() {
        String[] options = {
                "Registrar habitación",
                "Ver todas las habitaciones",
                "Ver habitaciones disponibles",
                "Exportar habitaciones a CSV",
                "Volver"
        };

        boolean running = true;
        while (running) {
            int choice = showOptionMenu("🏨 Gestión de Habitaciones - HotelNova", options);
            switch (choice) {
                case 0 -> registerRoom();
                case 1 -> listAllRooms();
                case 2 -> listAvailableRooms();
                case -1, 4 -> running = false;
            }
        }
    }

    private void registerRoom() {
        try {
            // 1. Número de habitación (int)
            String numStr = input("Número de habitación:");
            if (numStr == null || numStr.isBlank()) return;
            int number = Integer.parseInt(numStr.trim());

            // 2. Tipo de habitación (Enum SIMPLE, DOUBLE, FAMILY)
            String[] types = {"SIMPLE", "DOUBLE", "FAMILY"};
            int typeIdx = showOptionMenu("Seleccione Tipo:", types);
            if (typeIdx < 0) return;
            Room.RoomType type = Room.RoomType.valueOf(types[typeIdx]);

            // 3. Capacidad (int)
            String capStr = input("Capacidad de personas:");
            if (capStr == null) return;
            int capacity = Integer.parseInt(capStr.trim());

            // 4. Precio por noche (double)
            String priceStr = input("Precio por noche:");
            if (priceStr == null) return;
            double price = Double.parseDouble(priceStr.trim());

            // Creamos el objeto con los valores por defecto del modelo (ACTIVE y AVAILABLE)
            Room room = new Room(
                    number,
                    type,
                    capacity,
                    Room.RoomStatus.AVAILABLE,
                    true,
                    LocalDate.now(),
                    price
            );

            roomService.registerRoom(room);
            success("Habitación #" + number + " registrada exitosamente.");

        } catch (BusinessException e) {
            error(e.getMessage());
            error("Error de negocio: " + e.getMessage());
        } catch (NumberFormatException e) {
            error("Error: Ingrese valores numéricos válidos para número, capacidad y precio.");
        }
    }

    private void listAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        if (rooms.isEmpty()) {
            info("No hay habitaciones registradas.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== Listado de Habitaciones ===\n\n");
        sb.append(String.format("%-6s | %-10s | %-5s | %-10s | %-10s\n", "Nº", "TIPO", "CAP", "PRECIO", "ESTADO"));
        sb.append("------------------------------------------------------------\n");

        for (Room r : rooms) {
            sb.append(String.format("%-6d | %-10s | %-5d | $%-9.2f | %-10s\n",
                    r.getNumber(),
                    r.getType(),
                    r.getCapacity(),
                    r.getPricesPerNight(),
                    r.getStatus()));
        }
        info(sb.toString());
    }

    private void listAvailableRooms() {
        List<Room> rooms = roomService.getAvailableRooms();
        if (rooms.isEmpty()) {
            info("No hay habitaciones disponibles.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== Disponibles Ahora ===\n\n");
        for (Room r : rooms) {
            sb.append(String.format("#%d - %s (%d pers.) - $%.2f\n",
                    r.getNumber(), r.getType(), r.getCapacity(), r.getPricesPerNight()));
        }
        info(sb.toString());
    }


}