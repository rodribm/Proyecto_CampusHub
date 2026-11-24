package es.academia.campushub.repository;

import es.academia.campushub.entity.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;

// Declara repositorio Spring Data GrupoRepository y su responsabilidad en la aplicación.
public interface GrupoRepository extends JpaRepository<Grupo, Long> {}
