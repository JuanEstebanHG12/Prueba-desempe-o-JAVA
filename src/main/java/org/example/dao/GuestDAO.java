package org.example.dao;

import org.example.model.entity.Guest;
import java.util.Optional;

public interface GuestDAO extends GenericDAO<Guest, Integer> {

    Optional<Guest> findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);
}