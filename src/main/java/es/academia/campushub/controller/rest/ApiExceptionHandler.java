package es.academia.campushub.controller.rest;

import es.academia.campushub.util.exception.BusinessConflictException;
import es.academia.campushub.util.exception.InvalidInputException;
import es.academia.campushub.util.exception.PersistenciaPendienteException;
import es.academia.campushub.util.exception.ResourceNotFoundException;
import java.time.Instant;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Las reglas de integridad siguen siendo responsabilidad del alumno. */
// Anotación @RestControllerAdvice: Aplica manejo transversal de excepciones REST.
@RestControllerAdvice
// Convierte excepciones en respuestas HTTP uniformes.
public class ApiExceptionHandler {
    // Anotación @ExceptionHandler: Indica qué excepción procesa este método.
    @ExceptionHandler(PersistenciaPendienteException.class)

    // Compatibilidad con los stubs del proyecto inicial; no es una respuesta esperada en el flujo final.
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Map<String, Object>> pending(PersistenciaPendienteException ex) {
        return response(HttpStatus.NOT_IMPLEMENTED, "NOT_IMPLEMENTED", ex.getMessage());
    }

    // Anotación @ExceptionHandler: Indica qué excepción procesa este método.
    @ExceptionHandler(DataIntegrityViolationException.class)
    // Traduce UNIQUE, NOT NULL, CHECK y FK incumplidas a un conflicto sin filtrar detalles SQL.
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Map<String, Object>> integrity(DataIntegrityViolationException ex) {
        // No devolver SQL ni detalles internos al cliente.
        return response(HttpStatus.CONFLICT, "DATA_INTEGRITY", "Restricción de integridad incumplida");
    }

    // Anotación @ExceptionHandler: Indica qué excepción procesa este método.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Map<String, Object>> malformed(HttpMessageNotReadableException ex) {
        return response(HttpStatus.BAD_REQUEST, "BAD_JSON", "El cuerpo JSON no es válido");
    }

    // Anotación @ExceptionHandler: Indica qué excepción procesa este método.
    @ExceptionHandler(ResourceNotFoundException.class)
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Map<String, Object>> missing(ResourceNotFoundException ex) {
        return response(HttpStatus.NOT_FOUND, "NOT_FOUND", ex.getMessage());
    }

    // Anotación @ExceptionHandler: Indica qué excepción procesa este método.
    @ExceptionHandler(BusinessConflictException.class)
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Map<String, Object>> conflict(BusinessConflictException ex) {
        return response(HttpStatus.CONFLICT, "CONFLICT", ex.getMessage());
    }

    // Anotación @ExceptionHandler: Indica qué excepción procesa este método.
    @ExceptionHandler(InvalidInputException.class)
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Map<String, Object>> invalid(InvalidInputException ex) {
        return response(HttpStatus.BAD_REQUEST, "INVALID_INPUT", ex.getMessage());
    }

    // Construye el cuerpo común de error y fija su estado HTTP.
    private ResponseEntity<Map<String, Object>> response(
            HttpStatus status, String code, String message) {
        // El cuerpo común facilita al cliente interpretar el error sin conocer excepciones Java.
        return ResponseEntity.status(status)
                .body(Map.of("code", code, "message", message, "timestamp", Instant.now().toString()));
    }
}
