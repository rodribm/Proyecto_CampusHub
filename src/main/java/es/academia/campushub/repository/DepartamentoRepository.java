package es.academia.campushub.repository;

import es.academia.campushub.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

// Declara repositorio Spring Data DepartamentoRepository y su responsabilidad en la aplicación.
public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
    boolean existsByNombre(String nombre);
}
