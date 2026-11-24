package es.academia.campushub.service;

import es.academia.campushub.controller.dto.*;
import es.academia.campushub.document.SeguimientoDocument;
import es.academia.campushub.mapper.SeguimientoMapper;
import es.academia.campushub.repository.ActividadRepository;
import es.academia.campushub.repository.SeguimientoRepository;
import es.academia.campushub.util.exception.InvalidInputException;
import es.academia.campushub.util.exception.ResourceNotFoundException;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Casos de uso para guardar y recuperar seguimientos en MongoDB. Comprueba primero la actividad en
 * PostgreSQL; el vínculo entre ambos motores es lógico, no una clave foránea.
 */

// Anotación @Service: Registra la clase como servicio de aplicación.
@Service
// Guarda y recupera seguimientos Mongo de actividades.
public class SeguimientoService {
    // Campo seguimientos: Repositorio/servicio que persiste seguimientos en Mongo.
    private final SeguimientoRepository seguimientos;
    private final ActividadRepository actividades; // repositorio de B: solo existsById

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public SeguimientoService(SeguimientoRepository seguimientos, ActividadRepository actividades) {
        this.seguimientos = seguimientos;
        this.actividades = actividades;
    }

    // Anotación @CacheEvict: Invalida la entrada de caché asociada a la clave.
    @CacheEvict(cacheNames = "actividadDetalle", key = "'actividad:detalle:' + #actividadId")
    // Anotación @Transactional: Delimita el método dentro de una transacción.
    @Transactional
    // Valida la actividad y persiste en Mongo un registro de estructura flexible.
    public SeguimientoResponse registrarSeguimiento(Long actividadId, CreateSeguimientoRequest r) {
        // Validar la actividad evita crear referencias huérfanas en el flujo normal de la API.
        if (!actividades.existsById(actividadId)) {
            throw new ResourceNotFoundException("Actividad " + actividadId + " no existe");
        }
        if (r == null || r.tipo() == null || r.tipo().isBlank()) {
            throw new InvalidInputException("tipo es obligatorio");
        }
        if (r.datos() == null) {
            throw new InvalidInputException("datos es obligatorio y debe ser un objeto");
        }

        SeguimientoDocument document = new SeguimientoDocument();
        document.setActividadId(actividadId);
        document.setTipo(r.tipo().trim());
        document.setDatos(r.datos());
        document.setCreadoEn(java.time.Instant.now());
        return SeguimientoMapper.toResponse(seguimientos.save(document));
    }

    /** Devuelve los seguimientos en orden de creación; una consulta sin resultados produce lista vacía. */
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<SeguimientoResponse> seguimientosDe(Long actividadId) {
        return seguimientos.findByActividadIdOrderByCreadoEnAsc(actividadId).stream()
                .map(SeguimientoMapper::toResponse)
                .toList();
    }
}
