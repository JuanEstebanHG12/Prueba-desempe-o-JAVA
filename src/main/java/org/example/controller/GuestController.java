package org.example.controller;

import org.example.exception.BusinessException;
import org.example.model.entity.Guest;
import org.example.model.entity.User;
import org.example.service.GuestService;
import org.example.view.BaseView;

import java.util.List;

public class GuestController extends BaseView {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    public void showMenu(User userLogged) {
        String[] options;
        if (userLogged.getRole() == User.Role.ADMIN) {
            options = new String[]{"Registrar huésped", "Ver todos los huéspedes", "Desactivar huésped", "Volver"};
        } else {
            options = new String[]{"Ver todos los huéspedes", "Volver"};
        }

        boolean running = true;
        while (running) {
            int choice = showOptionMenu("👤 Gestión de Huéspedes", options);

            if (userLogged.getRole() == User.Role.ADMIN) {
                switch (choice) {
                    case 0 -> registerGuest();
                    case 1 -> listGuests();
                    case 2 -> deactivateGuest();
                    default -> running = false;
                }
            } else {
                switch (choice) {
                    case 0 -> listGuests();
                    default -> running = false;
                }
            }
        }
    }

    private void registerGuest() {
        try {
            String name = input("Nombre completo:");
            if (name == null || name.isBlank()) return;

            String email = input("Email:");
            if (email == null || email.isBlank()) email = "sin@email.com";

            String document = input("Número de documento:");
            if (document == null || document.isBlank()) return;

            // Ajuste al constructor: name, email, isActive, document
            Guest guest = new Guest(
                    name.trim().toUpperCase(),
                    email.trim().toLowerCase(),
                    true,
                    document.trim()
            );

            guestService.registerGuest(guest);
            success("Huésped registrado exitosamente.");

        } catch (BusinessException e) {
            error("Error: " + e.getMessage());
        }
    }

    private void listGuests() {
        List<Guest> guests = guestService.getAllGuests();
        if (guests.isEmpty()) {
            info("No hay huéspedes registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder("=== Listado de Huéspedes ===\n\n");
        sb.append(String.format("%-20s | %-15s | %-10s\n", "NOMBRE", "DOCUMENTO", "ESTADO"));
        sb.append("------------------------------------------------------------\n");

        for (Guest g : guests) {
            // Asumiendo que Guest hereda getName() y getEmail() de la clase padre
            // y tiene getDocument() e isActive() propios.
            sb.append(String.format("%-20.20s | %-15s | %-10s\n",
                    g.getName(),
                    g.getDocument(),
                    g.isActive() ? "ACTIVO" : "INACTIVO"));
        }
        info(sb.toString());
    }

    private void deactivateGuest() {
        // Si tu DAO/Service usa el documento como identificador en lugar del ID:
        String doc = input("Ingrese el Documento del huésped a desactivar:");
        if (doc == null || doc.isBlank()) return;

        try {
            if (confirm("¿Desea desactivar al huésped con documento " + doc + "?")) {
                guestService.deactivateGuest(Integer.parseInt(doc)); // Ajustar el service para recibir String doc
                success("Huésped desactivado.");
            }
        } catch (BusinessException e) {
            error(e.getMessage());
        }
    }
}