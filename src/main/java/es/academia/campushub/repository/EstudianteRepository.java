package es.academia.campushub.repository;

import es.academia.campushub.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

// Declara repositorio Spring Data EstudianteRepository y su responsabilidad en la aplicación.
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByEmail(String email);
}
