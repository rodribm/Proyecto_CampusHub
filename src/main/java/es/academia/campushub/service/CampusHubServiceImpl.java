package es.academia.campushub.service;

import es.academia.campushub.controller.dto.*;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Implementación fachada de CampusHubService. Distribuye cada operación entre los servicios de
 * personas, actividades, seguimientos y detalle.
 */

// Anotación @Service: Registra la clase como servicio de aplicación.
@Service
// Fachada que distribuye operaciones entre servicios especializados.
public class CampusHubServiceImpl implements CampusHubService {
    // Campo personas: Servicio especializado en personas y organización.
    private final PersonasService personas;
    // Campo actividades: Servicio o repositorio de operaciones de actividad.
    private final ActividadesService actividades;
    // Campo seguimientos: Repositorio/servicio que persiste seguimientos en Mongo.
    private final SeguimientoService seguimientos;
    // Campo detalle: Servicio que compone el detalle de actividad.
    private final DetalleService detalle;

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public CampusHubServiceImpl(
            PersonasService personas,
            ActividadesService actividades,
            SeguimientoService seguimientos,
            DetalleService detalle) {
        this.personas = personas;
        this.actividades = actividades;
        this.seguimientos = seguimientos;
        this.detalle = detalle;
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public GrupoResponse crearGrupo(CreateGrupoRequest request) {
        return personas.crearGrupo(request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public DepartamentoResponse crearDepartamento(CreateDepartamentoRequest request) {
        return personas.crearDepartamento(request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public EstudianteResponse crearEstudiante(CreateEstudianteRequest request) {
        return personas.crearEstudiante(request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public EstudianteResponse obtenerEstudiante(Long id) {
        return personas.obtenerEstudiante(id);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public DocenteResponse crearDocente(CreateDocenteRequest request) {
        return personas.crearDocente(request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public ContactoResponse guardarContacto(Long estudianteId, UpsertContactoRequest request) {
        return personas.guardarContacto(estudianteId, request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public ContactoResponse contacto(Long estudianteId) {
        return personas.contacto(estudianteId);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public ActividadResponse crearActividad(CreateActividadRequest request) {
        return actividades.crearActividad(request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public ActividadResponse obtenerActividad(Long id) {
        return actividades.obtenerActividad(id);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Aplica duplicidad y aforo dentro de una transacción protegida.
    public InscripcionResponse inscribir(Long actividadId, CreateInscripcionRequest request) {
        return actividades.inscribir(actividadId, request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<EstudianteResponse> participantes(Long actividadId) {
        return actividades.participantes(actividadId);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<ActividadHistorialResponse> historial(Long estudianteId) {
        return actividades.historial(estudianteId);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la entrada, persiste el recurso y construye su DTO.
    public EtiquetaResponse crearEtiqueta(CreateEtiquetaRequest request) {
        return actividades.crearEtiqueta(request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Asocia la etiqueta y sincroniza la caché del detalle.
    public void asociarEtiqueta(Long actividadId, Long etiquetaId) {
        actividades.asociarEtiqueta(actividadId, etiquetaId);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<ActividadResponse> actividadesPorEtiqueta(Long etiquetaId) {
        return actividades.actividadesPorEtiqueta(etiquetaId);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Valida la actividad y persiste en Mongo un registro de estructura flexible.
    public SeguimientoResponse registrarSeguimiento(
            Long actividadId, CreateSeguimientoRequest request) {
        return seguimientos.registrarSeguimiento(actividadId, request);
    }

    // Anotación @Override: Verifica que el método implementa o sobrescribe una declaración heredada.
    @Override
    // Reúne datos de servicios de persistencia y compone la respuesta.
    public ActividadDetalleResponse detalle(Long id) {
        return detalle.detalle(id);
    }
}
