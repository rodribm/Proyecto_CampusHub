package es.academia.campushub.mapper;

import es.academia.campushub.controller.dto.*;
import es.academia.campushub.entity.*;

/** Mapper manual. Ya está hecho. Requiere estar dentro de una transacción (LAZY). */
// Convierte entidades de actividad e inscripción a DTO.
public final class ActividadesMapper {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    private ActividadesMapper() {}

    // Convierte el modelo persistente al DTO público de la API.
    public static ActividadResponse toResponse(Actividad a) {
        return new ActividadResponse(
                a.getId(),
                a.getTitulo(),
                a.getDescripcion(),
                a.getTipo().name(), // <-- FIX: Extraemos el String del Enum
                a.getFechaPrevista().toString(),
                a.getMaxParticipantes(),
                a.getDocente().getId());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static InscripcionResponse toResponse(Inscripcion i) {
        return new InscripcionResponse(
                i.getId(),
                i.getActividad().getId(),
                i.getEstudiante().getId(),
                i.getFechaInscripcion().toString());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static EtiquetaResponse toResponse(Etiqueta e) {
        return new EtiquetaResponse(e.getId(), e.getNombre());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static ActividadHistorialResponse toHistorial(Inscripcion i) {
        Actividad a = i.getActividad();
        return new ActividadHistorialResponse(
                a.getId(),
                a.getTitulo(),
                a.getTipo().name(), // <-- FIX: Extraemos el String del Enum
                a.getFechaPrevista().toString(),
                i.getFechaInscripcion().toString(),
                PersonasMapper.toResponse(a.getDocente()));
    }
}
