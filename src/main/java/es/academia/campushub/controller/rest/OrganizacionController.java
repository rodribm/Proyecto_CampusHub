package es.academia.campushub.controller.rest;

import es.academia.campushub.controller.dto.*;
import es.academia.campushub.service.CampusHubService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Anotación @RestController: Declara un controlador REST que serializa los valores de respuesta.
@RestController
// Expone creación de departamentos, docentes y grupos.
public class OrganizacionController {
    // Campo service: Fachada de casos de uso que utiliza el controller.
    private final CampusHubService service;

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public OrganizacionController(CampusHubService service) {
        this.service = service;
    }

    // La clave y TTL de Redis están en RedisCacheConfig; los cambios relevantes expulsan esta entrada.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/grupos")
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<GrupoResponse> grupo(@RequestBody CreateGrupoRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearGrupo(r));
    }

    // Da de alta un departamento antes de registrar docentes asociados.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/departamentos")
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<DepartamentoResponse> departamento(
            // Anotación @RequestBody: Deserializa el JSON recibido al DTO del argumento.
            @RequestBody CreateDepartamentoRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearDepartamento(r));
    }

    // Da de alta un docente que pertenece a un departamento existente.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/docentes")
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<DocenteResponse> docente(@RequestBody CreateDocenteRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearDocente(r));
    }
}
