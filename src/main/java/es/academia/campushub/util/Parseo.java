package es.academia.campushub.util;

import es.academia.campushub.util.exception.InvalidInputException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Utilidad compartida: convierte textos ISO (YYYY-MM-DD) a fechas y lanza 400 si no son válidos.
 */
// Utilidades para normalizar texto y convertir fechas ISO.
public final class Parseo {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    private Parseo() {}

    // Valida y convierte el valor; los errores se traducen a entrada inválida.
    public static LocalDate fecha(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new InvalidInputException("Falta el campo obligatorio: " + campo);
        }
        try {
            return LocalDate.parse(valor.strip());
        } catch (DateTimeParseException e) {
            throw new InvalidInputException("Fecha inválida en " + campo + " (formato YYYY-MM-DD)");
        }
    }

    // Valida y convierte el valor; los errores se traducen a entrada inválida.
    public static LocalDate fechaOpcional(String valor, String campo) {
        return (valor == null || valor.isBlank()) ? null : fecha(valor, campo);
    }

    // Valida y convierte el valor; los errores se traducen a entrada inválida.
    public static String texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new InvalidInputException("Falta el campo obligatorio: " + campo);
        }
        return valor.strip();
    }
}
