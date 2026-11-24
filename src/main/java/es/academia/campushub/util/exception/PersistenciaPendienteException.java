package es.academia.campushub.util.exception;

// Archivo de excepción de negocio; las responsabilidades se explican junto a las declaraciones.

// Declara excepción de negocio PersistenciaPendienteException y su responsabilidad en la aplicación.
public class PersistenciaPendienteException extends RuntimeException {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public PersistenciaPendienteException(String operacion) {
        super("Falta implementar persistencia: " + operacion);
    }
}
