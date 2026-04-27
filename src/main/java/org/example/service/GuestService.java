package org.example.service;

import org.example.dao.GuestDAO;
import org.example.exception.BusinessException;
import org.example.model.entity.Guest;
import org.example.view.BaseView;

import java.util.List;
import java.util.Optional;

public class GuestService extends BaseView {

    private final GuestDAO guestDAO;

    public GuestService(GuestDAO guestDAO) {
        this.guestDAO = guestDAO;
    }

    public void registerGuest(Guest guest) {
        if (guestDAO.existsByDocumentNumber(guest.getDocument())) {
            throw new BusinessException("Ya existe un huésped con el documento: " + guest.getDocument());
        }
        guestDAO.save(guest);
        info("Huésped registrado: " + guest.getName());
    }

    public void updateGuest(Guest guest) {
        guestDAO.update(guest);
    }

    public void deactivateGuest(int id) {
        Guest guest = guestDAO.findById(id)
                .orElseThrow(() -> new BusinessException("Huésped no encontrado."));
        guest.setActive(false);
        guestDAO.update(guest);
        info("Huésped desactivado: " + guest.getName());
    }

    public List<Guest> getAllGuests() {
        return guestDAO.findAll();
    }

    public Optional<Guest> findById(int id) {
        return guestDAO.findById(id);
    }
}