package fr.epf.restaurant.exception;

public class RessourceNotFoundException extends RuntimeException {

    public RessourceNotFoundException(String message) {
        super(message);
    }
}