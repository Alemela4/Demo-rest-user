package com.example.Demo_rest_user.service.api;

import com.example.Demo_rest_user.model.dto.User;

import java.util.List;

/**
 * Interfaccia per la gestione delle operazioni CRUD (Create, Read, Update, Delete) sugli utenti
 */
public interface IUserService {

    /**
     * Restituisce la lista di tutti gli utenti
     *
     * @return La lista di tutti gli utenti
     */
    List<User> getAllUsers();

    /**
     * Restituisce un utente dato il suo indirizzo email
     *
     * @param email L'email dell'utente
     * @return L'utente corrispondente o null se non esiste
     */
    User getUserByEmail(String email);

    /**
     * Crea un nuovo utente
     *
     * @param user L'utente da creare
     * @return L'utente creato o null se non è stato possibile
     */
    User createUser(User user);

    /**
     * Aggiorna un utente esistente
     *
     * @param email         L'email dell'utente da aggiornare
     * @param updatedUser   I dati aggiornati dall'utente
     * @return              L'utente aggiornato
     */
    User updateUser(String email, User updatedUser);

    /**
     * Elimina un utente dato il suo indirizzo email
     *
     * @param email L'indirizzo email dell'utente da eliminare
     * @return      TRUE, se l'utente è stato eliminato. FALSE altrimenti
     */
    boolean deleteUser(String email);

}
