package org.example.view;

import org.example.dao.UserDAO;
import org.example.model.entity.User;

import java.util.Optional;


public class ViewImpl {
    BaseView bv = new BaseView();
    public User login(UserDAO userDAO) {
        int attempts = 0;
        while (attempts < 3) {
            String email = bv.input("Email:");
            if (email == null) return null;

            String password = bv.input("Contraseña:");
            if (password == null) return null;

            // 1. Buscamos al usuario SOLO por email
            Optional<User> userOpt = userDAO.findByEmail(email);

            if (userOpt.isPresent()) {
                User user = userOpt.get();

                // 2. Aquí es donde ocurre la magia de BCrypt
                // password = lo que escribió el usuario ("12345")
                // user.getPassword() = el hash de la DB ("$2a$12$...")
                if (org.mindrot.jbcrypt.BCrypt.checkpw(password, user.getPassword())) {
                    bv.success("¡Bienvenido, " + user.getName() + "!");
                    return user;
                }
            }

            attempts++;
            bv.error("Credenciales incorrectas. Intento " + attempts + " de 3.");
        }
        bv.error("Demasiados intentos fallidos.");
        return null;
    }
}
