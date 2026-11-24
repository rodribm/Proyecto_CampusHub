package es.academia.campushub.repository;

import es.academia.campushub.entity.Etiqueta;
import org.springframework.data.jpa.repository.JpaRepository;

// Declara repositorio Spring Data EtiquetaRepository y su responsabilidad en la aplicación.
public interface EtiquetaRepository extends JpaRepository<Etiqueta, Long> {
    boolean existsByNombre(String nombre);
}
