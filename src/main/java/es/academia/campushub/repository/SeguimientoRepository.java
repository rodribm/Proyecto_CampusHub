package es.academia.campushub.repository;

import es.academia.campushub.document.SeguimientoDocument;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

// Declara repositorio Spring Data SeguimientoRepository y su responsabilidad en la aplicación.
public interface SeguimientoRepository extends MongoRepository<SeguimientoDocument, String> {
    List<SeguimientoDocument> findByActividadIdOrderByCreadoEnAsc(Long actividadId);
}
