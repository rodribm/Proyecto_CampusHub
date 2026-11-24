package es.academia.campushub.mapper;

import es.academia.campushub.controller.dto.SeguimientoResponse;
import es.academia.campushub.document.SeguimientoDocument;

// Convierte un documento Mongo a su DTO.
public final class SeguimientoMapper {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    private SeguimientoMapper() {}

    // Convierte el modelo persistente al DTO público de la API.
    public static SeguimientoResponse toResponse(SeguimientoDocument d) {
        return new SeguimientoResponse(
                d.getId(),
                d.getActividadId(),
                d.getTipo(),
                d.getDatos(),
                d.getCreadoEn() == null ? null : d.getCreadoEn().toString());
    }
}
