package es.academia.campushub.util.exception;

// Archivo de excepción de negocio; las responsabilidades se explican junto a las declaraciones.

// Declara excepción de negocio ResourceNotFoundException y su responsabilidad en la aplicación.
public class ResourceNotFoundException extends RuntimeException {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
