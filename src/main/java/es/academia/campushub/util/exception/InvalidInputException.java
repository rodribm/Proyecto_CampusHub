package es.academia.campushub.util.exception;

// Archivo de excepción de negocio; las responsabilidades se explican junto a las declaraciones.

// Declara excepción de negocio InvalidInputException y su responsabilidad en la aplicación.
public class InvalidInputException extends RuntimeException {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public InvalidInputException(String message) {
        super(message);
    }
}
