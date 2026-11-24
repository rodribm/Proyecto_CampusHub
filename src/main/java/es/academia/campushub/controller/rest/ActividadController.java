package es.academia.campushub.controller.rest;

import es.academia.campushub.controller.dto.*;
import es.academia.campushub.service.CampusHubService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Anotación @RestController: Declara un controlador REST que serializa los valores de respuesta.
@RestController
// Expone por HTTP la gestión y consulta de actividades.
public class ActividadController {
    // Campo service: Fachada de casos de uso que utiliza el controller.
    private final CampusHubService service;

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public ActividadController(CampusHubService service) {
        this.service = service;
    }

    // POST crea un recurso nuevo; por contrato responde 201 Created con el DTO generado.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/actividades")

    // Valida la entrada, persiste el recurso y construye su DTO.
    public ResponseEntity<ActividadResponse> crear(@RequestBody CreateActividadRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearActividad(r));
    }

    // GET consulta una actividad existente; si no existe, el servicio lanza un error 404.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/actividades/{id}")

    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public ActividadResponse obtener(@PathVariable Long id) {
        return service.obtenerActividad(id);
    }

    // El id de ruta identifica la actividad y el cuerpo aporta el estudiante que se quiere inscribir.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/actividades/{id}/inscripciones")

    // Aplica duplicidad y aforo dentro de una transacción protegida.
    public ResponseEntity<InscripcionResponse> inscribir(

            // Anotación @PathVariable: Vincula el argumento con una variable de la ruta.
            @PathVariable Long id, @RequestBody CreateInscripcionRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.inscribir(id, r));
    }

    // Devuelve la lista de estudiantes inscritos; si no hay inscripciones, será una lista vacía.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/actividades/{id}/inscripciones")

    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<EstudianteResponse> participantes(@PathVariable Long id) {
        return service.participantes(id);
    }

    // Guarda en MongoDB el objeto de seguimiento flexible asociado a la actividad.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/actividades/{id}/seguimientos")

    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<SeguimientoResponse> seguimiento(

            // Anotación @PathVariable: Vincula el argumento con una variable de la ruta.
            @PathVariable Long id, @RequestBody CreateSeguimientoRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrarSeguimiento(id, r));
    }

    // Ensambla los datos de actividad, docente, plazas, estudiantes, etiquetas y seguimientos.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/actividades/{id}/detalle")

    // Reúne datos de servicios de persistencia y compone la respuesta.
    public ActividadDetalleResponse detalle(@PathVariable Long id) {
        return service.detalle(id);
    }
}
