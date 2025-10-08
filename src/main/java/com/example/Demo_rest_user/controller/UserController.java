package com.example.Demo_rest_user.controller;

import com.example.Demo_rest_user.model.dto.User;
import com.example.Demo_rest_user.service.api.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST per la gestione degli utenti
 */
@RestController
@RequestMapping("/users") // Da un prefisso comune agli endpoint della classe
public class UserController {

    private final IUserService userService;

    /**
     * Costruttore per iniettare il servizio utente
     * @param userService Il servizio utente
     */
    @Autowired
    public UserController(IUserService userService) {
        this.userService = userService;
    }

    /**
     * Restituisce una lista di utenti
     * @return La lista di utenti
     */
    @GetMapping
    public List<User> getAllUsers() {
        // TODO order by email, name, surname <> asc/desc
        return userService.getAllUsers();
    }

    /**
     * Restituisce un utente dato il suo indirizzo email
     * @param email L'email dell'utente
     * @return L'utente corrispondente o 404 se non trovato
     */
    @GetMapping("/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        if (user == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(user);
    }

    /**
     * Crea un nuovo utente
     * @param user Utente da creare
     * @return L'utente creato o bad request se non è stato possibile
     */
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        if (createdUser == null) ResponseEntity.badRequest().build();
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    /**
     * Aggiorna i dati di un utente
     * @param email         L'email dell'utente da aggiornare
     * @param updatedUser   I dati aggiornati
     * @return              L'utente aggiornato o 404 se non esiste
     */
    @PutMapping("/{email}")
    public ResponseEntity<User> updateUser(@PathVariable String email,
                                           @RequestBody User updatedUser) {
        User user = userService.updateUser(email, updatedUser);
        if (user == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(user);
    }

    /**
     * Elimina un utente dato il suo indirizzo email
     * @param email L'email dell'utente da eliminare
     * @return Torna 204 se l'utente è eliminato, 404 altrimenti
     */
    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deleteUser(@PathVariable String email) {
        boolean deleted = userService.deleteUser(email);
        if (deleted) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}
