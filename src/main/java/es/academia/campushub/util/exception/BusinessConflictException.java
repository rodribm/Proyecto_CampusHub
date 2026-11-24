package es.academia.campushub.util.exception;

// Archivo de excepción de negocio; las responsabilidades se explican junto a las declaraciones.

// Declara excepción de negocio BusinessConflictException y su responsabilidad en la aplicación.
public class BusinessConflictException extends RuntimeException {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public BusinessConflictException(String message) {
        super(message);
    }
}