package es.academia.campushub.repository;

import es.academia.campushub.entity.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

// Declara repositorio Spring Data DocenteRepository y su responsabilidad en la aplicación.
public interface DocenteRepository extends JpaRepository<Docente, Long> {
    boolean existsByEmail(String email);
}
