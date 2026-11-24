package es.academia.campushub.service;

import es.academia.campushub.controller.dto.*;
import java.util.List;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

/**
 * Ensambla en una sola respuesta REST los datos de PostgreSQL y MongoDB y usa Redis como caché
 * temporal. Las listas se obtienen de los servicios, que devuelven listas vacías si no hay datos.
 */

// Anotación @Service: Registra la clase como servicio de aplicación.
@Service
// Compone el detalle desde PostgreSQL y Mongo y lo cachea en Redis.
public class DetalleService {
    // Campo actividades: Servicio o repositorio de operaciones de actividad.
    private final ActividadesService actividades;
    // Campo personas: Servicio especializado en personas y organización.
    private final PersonasService personas;
    // Campo seguimientos: Repositorio/servicio que persiste seguimientos en Mongo.
    private final SeguimientoService seguimientos;

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public DetalleService(
            ActividadesService actividades, PersonasService personas, SeguimientoService seguimientos) {
        this.actividades = actividades;
        this.personas = personas;
        this.seguimientos = seguimientos;
    }

    // Anotación @Cacheable: Consulta la caché y almacena el resultado si no existe entrada.
    @Cacheable(cacheNames = "actividadDetalle", key = "'actividad:detalle:' + #id")
    // Reúne datos de servicios de persistencia y compone la respuesta.
    public ActividadDetalleResponse detalle(Long id) {
        // Cada servicio consulta su motor; el DTO final oculta al cliente dónde se guarda cada pieza.
        ActividadResponse actividad = actividades.obtenerActividad(id); // 404 si no existe
        DocenteResponse responsable = personas.obtenerDocente(actividad.docenteId());
        int ocupadas = actividades.plazasOcupadas(id);
        int disponibles = actividad.maxParticipantes() - ocupadas;
        List<EstudianteResponse> estudiantes = actividades.participantes(id);
        List<EtiquetaResponse> etiquetas = actividades.etiquetasDe(id);
        List<SeguimientoResponse> registros = seguimientos.seguimientosDe(id);
        // TODO(C): comprobad que ninguna lista sale null; añadid (opcional) la caché con Redis aquí.
        // La clave y TTL de Redis están en RedisCacheConfig; los cambios relevantes expulsan esta entrada.
        return new ActividadDetalleResponse(
                actividad, responsable, ocupadas, disponibles, estudiantes, etiquetas, registros);
    }
}
