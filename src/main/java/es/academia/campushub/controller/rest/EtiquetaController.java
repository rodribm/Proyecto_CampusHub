package es.academia.campushub.controller.rest;

import es.academia.campushub.controller.dto.ActividadResponse;
import es.academia.campushub.controller.dto.CreateEtiquetaRequest;
import es.academia.campushub.controller.dto.EtiquetaResponse;
import es.academia.campushub.service.CampusHubService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Anotación @RestController: Declara un controlador REST que serializa los valores de respuesta.
@RestController
// Expone creación y asociación de etiquetas.
public class EtiquetaController {
    // Campo service: Fachada de casos de uso que utiliza el controller.
    private final CampusHubService service;

    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    public EtiquetaController(CampusHubService service) {
        this.service = service;
    }

    // Crea una etiqueta reutilizable; la base de datos impide duplicar su nombre.
    // Anotación @PostMapping: Asocia el método a una petición POST en la ruta indicada.
    @PostMapping("/api/etiquetas")
    // Valida la entrada, persiste el recurso y construye su DTO.
    public ResponseEntity<EtiquetaResponse> crear(@RequestBody CreateEtiquetaRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearEtiqueta(r));
    }

    // PUT es idempotente: repetir la asociación no debe crear otra fila en la tabla intermedia.
    // Anotación @PutMapping: Asocia el método a una petición PUT en la ruta indicada.
    @PutMapping("/api/actividades/{id}/etiquetas/{etiquetaId}")
    // Implementa la operación descrita por su nombre y devuelve su resultado.
    public ResponseEntity<Void> asociar(@PathVariable Long id, @PathVariable Long etiquetaId) {
        service.asociarEtiqueta(id, etiquetaId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // Busca actividades asociadas a la etiqueta indicada.
    // Anotación @GetMapping: Asocia el método a una petición GET en la ruta indicada.
    @GetMapping("/api/etiquetas/{id}/actividades")
    // Consulta un recurso o relación persistida y la transforma a respuesta.
    public List<ActividadResponse> actividades(@PathVariable Long id) {
        return service.actividadesPorEtiqueta(id);
    }
}
