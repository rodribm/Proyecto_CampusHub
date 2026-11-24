package es.academia.campushub.controller.rest;

import es.academia.campushub.controller.dto.*;
import es.academia.campushub.service.CampusHubService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Anotación @RestController: Declara un controlador REST que serializa los valores de respuesta.
@RestController
// Expone operaciones de estudiantes, historial y contacto.
public class EstudianteController {
    // Campo uc: Fachada de casos de uso que utiliza el controller.
    private final CampusHubService uc;

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public EstudianteController(CampusHubService uc) {
        this.uc = uc;
    }

    // Crea el estudiante; el servicio valida campos y referencias antes de guardar.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/estudiantes")
    // Valida la entrada, persiste el recurso y construye su DTO.
    public ResponseEntity<EstudianteResponse> crear(@RequestBody CreateEstudianteRequest r) {
        return ResponseEntity.status(201).body(uc.crearEstudiante(r));
    }

    // Recupera un estudiante por su clave primaria.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/estudiantes/{id}")
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public EstudianteResponse obtener(@PathVariable Long id) {
        return uc.obtenerEstudiante(id);
    }

    // Historial calculado desde las inscripciones persistidas en PostgreSQL.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/estudiantes/{id}/actividades")
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<ActividadHistorialResponse> historial(@PathVariable Long id) {
        return uc.historial(id);
    }

    // PUT funciona como upsert: crea la ficha si no existe o sustituye sus datos si ya existe.
    // Anotación @PutMapping: Asocia el método a una petición PUT en la ruta indicada.
    @PutMapping("/api/estudiantes/{id}/contacto")
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public ContactoResponse contactoGuardar(
            // Anotación @PathVariable: Vincula el argumento con una variable de la ruta.
            @PathVariable Long id, @RequestBody UpsertContactoRequest r) {
        return uc.guardarContacto(id, r);
    }

    // Consulta la ficha única asociada al estudiante.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/estudiantes/{id}/contacto")
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public ContactoResponse contacto(@PathVariable Long id) {
        return uc.contacto(id);
    }
}
