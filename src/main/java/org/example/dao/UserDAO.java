package org.example.dao;

import org.example.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserDAO extends GenericDAO<User, Integer> {
    boolean findByEmailAndPassword(String username, String password);
}
