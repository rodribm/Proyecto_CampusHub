package es.academia.campushub.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * columna (NOT NULL, longitud máxima, UNIQUE) y no solo en el código Java. Copiad este patrón.
 */
// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(name = "departamento")
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Declara entidad JPA Departamento y su responsabilidad en la aplicación.
public class Departamento {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 100, unique = true)
    // Campo nombre: Nombre visible del elemento.
    private String nombre;

    // Anotación @OneToMany: Define el lado colección de una relación uno a muchos.
    @OneToMany(mappedBy = "departamento")
    // Campo docentes: Repositorio de docentes.
    private Set<Docente> docentes = new HashSet<>();
}
