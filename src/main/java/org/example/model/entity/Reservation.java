package org.example.model.entity;

import java.time.LocalDate;


public class Reservation {

    public enum Status { ACTIVE, CHECKED_OUT, CANCELLED }

    private int id;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int idGuest;
    private int idRoom;
    private boolean status;
    private double totalPrice;


    private String roomNumber;
    private String guestName;

    // Constructor vacío requerido para frameworks o inicializaciones limpias
    public Reservation() {}

    // Constructor para insertar nuevas reservas (sin ID porque es SMALLSERIAL)
    public Reservation(LocalDate checkIn, LocalDate checkOut, int idGuest, int idRoom, boolean status, double totalPrice) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.idGuest = idGuest;
        this.idRoom = idRoom;
        this.status = status;
        this.totalPrice = totalPrice;
    }

    // Constructor completo para recuperar datos de la BD
    public Reservation(int id, LocalDate checkIn, LocalDate checkOut, int idGuest, int idRoom, boolean status, double totalPrice) {
        this.id = id;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.idGuest = idGuest;
        this.idRoom = idRoom;
        this.status = status;
        this.totalPrice = totalPrice;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }

    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    public int getIdGuest() { return idGuest; }
    public void setIdGuest(int idGuest) { this.idGuest = idGuest; }

    public int getIdRoom() { return idRoom; }
    public void setIdRoom(int idRoom) { this.idRoom = idRoom; }

    public boolean isStatus() { return status; } // Por convención de Java para booleanos
    public void setStatus(boolean status) { this.status = status; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    @Override
    public String toString() {
        return String.format("Reserva #%d | Habitación: %s | Huésped: %s | Entrada: %s | Salida: %s | Pago: %.2f",
                id, roomNumber, guestName, checkIn, checkOut, totalPrice);
    }
}