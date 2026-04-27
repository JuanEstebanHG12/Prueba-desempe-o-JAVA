package org.example.controller;

//import org.example.exception.BusinessException;
//import org.example.model.entity.Guest;
//import org.example.model.entity.Reservation;
//import org.example.model.entity.Room;
//import org.example.model.entity.User;
//import org.example.service.CsvExportService;
//import org.example.service.GuestService;
//import org.example.service.ReservationService;
//import org.example.service.RoomService;
//import org.example.util.AppLogger;
import org.example.view.BaseView;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReservationController extends BaseView {

//    private final ReservationService reservationService;
//    private final RoomService roomService;
//    private final GuestService guestService;
//    private final CsvExportService csvService;
//    private final User loggedUser;
//    private final AppLogger logger = AppLogger.getInstance();
//
//    public ReservationController(ReservationService reservationService, RoomService roomService,
//                                 GuestService guestService, CsvExportService csvService,
//                                 User loggedUser) {
//        this.reservationService = reservationService;
//        this.roomService = roomService;
//        this.guestService = guestService;
//        this.csvService = csvService;
//        this.loggedUser = loggedUser;
//    }

    public void showMenu() {
        String[] options = {
                "Nueva reserva",
                "Ver reservas activas",
                "Realizar check-out",
                "Exportar reservas a CSV",
                "Volver"
        };
        boolean running = true;
        while (running) {
            int choice = showOptionMenu("Gestión de Reservas", options);
            switch (choice) {
                case 0 -> System.out.println("0");//createReservation();
                case 1 -> System.out.println("1");//listActiveReservations();
                case 2 -> System.out.println("2");//checkOut();
                case 3 -> System.out.println("3");//exportReservationsCSV();
                default -> running = false;
            }
        }
    }

//    private void createReservation() {
//        try {
//            // Show available rooms to help the user
//            List<Room> available = roomService.getAvailableRooms();
//            if (available.isEmpty()) {
//                info("No hay habitaciones disponibles en este momento.");
//                return;
//            }
//
//            StringBuilder roomList = new StringBuilder("Habitaciones disponibles:\n");
//            for (Room r : available) {
//                roomList.append(String.format("  ID: %d | #%s | %s | $%.2f/noche\n",
//                        r.getId(), r.getRoomNumber(), r.getPricePerNight()));
//            }
//            info(roomList.toString());
//
//            String roomIdStr = input("ID de la habitación:");
//            if (roomIdStr == null) return;
//            int roomId = Integer.parseInt(roomIdStr.trim());
//
//            // Show guests
//            List<Guest> guests = guestService.getAllGuests();
//            StringBuilder guestList = new StringBuilder("Huéspedes activos:\n");
//            for (Guest g : guests) {
//                if (g.isActive()) {
//                    guestList.append(String.format("  ID: %d | %s | Doc: %s\n",
//                            g.getId(), g.getFullName(), g.getDocumentNumber()));
//                }
//            }
//            info(guestList.toString());
//
//            String guestIdStr = input("ID del huésped:");
//            if (guestIdStr == null) return;
//            int guestId = Integer.parseInt(guestIdStr.trim());
//
//            String checkInStr = input("Fecha de check-in (YYYY-MM-DD):");
//            if (checkInStr == null) return;
//            String checkOutStr = input("Fecha de check-out (YYYY-MM-DD):");
//            if (checkOutStr == null) return;
//
//            LocalDate checkIn = LocalDate.parse(checkInStr.trim());
//            LocalDate checkOut = LocalDate.parse(checkOutStr.trim());
//
//            reservationService.createReservation(roomId, guestId, loggedUser.getId(), checkIn, checkOut);
//            success("Reserva creada exitosamente.");
//
//        } catch (BusinessException e) {
//            error(e.getMessage());
//            logger.error("Error en reserva: " + e.getMessage());
//        } catch (NumberFormatException e) {
//            error("ID inválido. Ingrese un número entero.");
//        } catch (DateTimeParseException e) {
//            error("Formato de fecha inválido. Use YYYY-MM-DD (ejemplo: 2025-12-25).");
//        }
//    }
//
//    private void listActiveReservations() {
//        List<Reservation> reservations = reservationService.getActiveReservations();
//        if (reservations.isEmpty()) { info("No hay reservas activas."); return; }
//
//        StringBuilder sb = new StringBuilder("=== Reservas Activas ===\n\n");
//        for (Reservation r : reservations) {
//            sb.append(String.format(
//                    "ID: %d | Hab: %s | Huésped: %s\n   Check-in: %s | Check-out: %s | Total: $%.2f\n\n",
//                    r.getId(), r.getRoomNumber(), r.getGuestName(),
//                    r.getCheckIn(), r.getCheckOut(), r.getTotalCost()));
//        }
//        info(sb.toString());
//    }
//
//    private void checkOut() {
//        try {
//            String roomIdStr = input("ID de la habitación para check-out:");
//            if (roomIdStr == null) return;
//            int roomId = Integer.parseInt(roomIdStr.trim());
//
//            if (confirm("¿Confirmar check-out para la habitación ID " + roomId + "?")) {
//                reservationService.checkOut(roomId);
//                success("Check-out realizado. La habitación está disponible nuevamente.");
//            }
//        } catch (BusinessException e) {
//            error(e.getMessage());
//            logger.error("Error en check-out: " + e.getMessage());
//        } catch (NumberFormatException e) {
//            error("ID inválido.");
//        }
//    }
//
//    private void exportReservationsCSV() {
//        try {
//            csvService.exportActiveReservations(reservationService.getActiveReservations());
//            success("Reporte de reservas exportado correctamente.");
//        } catch (Exception e) {
//            error("No se pudo exportar: " + e.getMessage());
//        }
//    }
}
