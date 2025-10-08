package com.example.Demo_rest_user.service.impl;

import com.example.Demo_rest_user.model.dto.User;
import com.example.Demo_rest_user.service.api.IUserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementazione dell'interfaccia di servizio per la gestione utenti
 */
@Service
public class UserServiceImpl implements IUserService {

    // Simuliamo un repository in memoria
    private final List<User> users = new ArrayList<>();

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(users); // Ritorniamo un clone della lista che abbiamo in memoria
    }

    @Override
    public User getUserByEmail(String email) {
//        for (User u : users)
//            if (u.email().equals(email))
//                return u;
//        return null;

        // Versione stream
        return users.stream()
                .filter(user -> user.email().equals(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public User createUser(User user) {
        // TODO check se utente esiste con email -> return null
        users.add(user);
        return user;
    }

    @Override
    public User updateUser(String email, User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).email().equals(email)) {
                users.set(i, updatedUser);
                return updatedUser;
            }
        }
        return null;
    }

    @Override
    public boolean deleteUser(String email) {
        return users.removeIf(user -> user.email().equals(email));
    }
}
