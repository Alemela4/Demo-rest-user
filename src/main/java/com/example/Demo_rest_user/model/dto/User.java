package com.example.Demo_rest_user.model.dto;

/***
 * Il record in java è una data class immutabile
 * Rappresenta un utente con nome, cognome ed email
 * Garantisce che i campi non siano null o vuoti
 *
 * @param name     Il nome dell'utente.
 * @param surname  Il cognome dell'utente.
 * @param email    L'email dell'utente.
 */
public record User(
        String name,
        String surname,
        String email
) {

    /**
     * Costruttore del record User
     * Valida che i campi non siano nulli o vuoti
     *
     * @param name     Il nome dell'utente.
     * @param surname  Il cognome dell'utente.
     * @param email    L'email dell'utente.
     * @throws IllegalArgumentException se un campo è vuoto o null
     */
    public User {
       if (name == null || name.isBlank())
           throw new IllegalArgumentException("Name cannot be null");
       if (surname == null || surname.isBlank())
           throw new IllegalArgumentException("Surname cannot be null");
       if (email == null || email.isBlank())
           throw new IllegalArgumentException("Email cannot be null");
    }
}
