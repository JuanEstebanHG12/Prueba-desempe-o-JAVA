package org.example.model.entity;

import java.time.LocalDate;

/**
 * Represents a hotel room adjusted to the provided SQL schema.
 */
public class Room {

    // Enums alineados exactamente con los CHECK de tu base de datos
    public enum RoomType { SIMPLE, DOUBLE, FAMILY }
    public enum RoomStatus { AVAILABLE, OCCUPIED }

    private int id;
    private int number;            // "number" SMALLINT
    private RoomType type;         // "type" VARCHAR(30)
    private int capacity;          // "capacity" SMALLINT
    private RoomStatus status;     // "status" VARCHAR(20)
    private boolean isActive;      // "isActive" BOOLEAN
    private LocalDate createdAt;   // "createdAt" DATE
    private double pricesPerNight; // "pricesPerNight" DECIMAL

    public Room() {}

    // Constructor para insertar nuevas habitaciones (sin ID ni createdAt si se manejan en DB)
    public Room(int number, RoomType type, int capacity, RoomStatus status,
                boolean isActive, LocalDate createdAt, double pricesPerNight) {
        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.status = status;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.pricesPerNight = pricesPerNight;
    }

    // Constructor completo para recuperar de la BD
    public Room(int id, int number, RoomType type, int capacity, RoomStatus status,
                boolean isActive, LocalDate createdAt, double pricesPerNight) {
        this.id = id;
        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.status = status;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.pricesPerNight = pricesPerNight;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public RoomType getType() { return type; }
    public void setType(RoomType type) { this.type = type; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public RoomStatus getStatus() { return status; }
    public void setStatus(RoomStatus status) { this.status = status; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public double getPricesPerNight() { return pricesPerNight; }
    public void setPricesPerNight(double pricesPerNight) { this.pricesPerNight = pricesPerNight; }

    @Override
    public String toString() {
        return String.format("Habitación #%d | Tipo: %s | Capacidad: %d | Precio: %.2f | Estado: %s",
                number, type, capacity, pricesPerNight, status);
    }
}