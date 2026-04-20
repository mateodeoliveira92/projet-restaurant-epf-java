package fr.epf.restaurant.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RessourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(RessourceNotFoundException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(StockInsuffisantException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleStock(StockInsuffisantException ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(CommandeInvalideException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleCommande(CommandeInvalideException ex) {
        return ex.getMessage();
    }
}