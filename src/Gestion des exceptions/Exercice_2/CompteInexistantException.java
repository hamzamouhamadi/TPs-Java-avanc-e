package Exercice_2;

public class CompteInexistantException extends RuntimeException {
    public CompteInexistantException(String message) {
        super(message);
    }
}
