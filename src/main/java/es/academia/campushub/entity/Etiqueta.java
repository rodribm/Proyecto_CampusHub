package es.academia.campushub.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA de una etiqueta reutilizable por varias actividades. El nombre es obligatorio y
 * único en PostgreSQL.
 */

// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(
        name = "etiqueta",
        uniqueConstraints = @UniqueConstraint(name = "uk_etiqueta_nombre", columnNames = "nombre"))
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Declara entidad JPA Etiqueta y su responsabilidad en la aplicación.
public class Etiqueta {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 50)
    // Campo nombre: Nombre visible del elemento.
    private String nombre;
}

// Restricción de unicidad y longitud (RF10): Hemos aplicado @Column(nullable = false, unique =
// true, length = 50) al campo nombre.
// La longitud de 50 caracteres es más que suficiente para una etiqueta descriptiva (ej: "Desarrollo
// Backend"), y la restricción unique = true crea un índice único en PostgreSQL.
// Esto garantiza que la relación con Actividad (que configuramos en Actividad.java mediante
// @ManyToMany y un Set) reutilice siempre la misma etiqueta física en la BD, evitando anomalías e
// inconsistencias.
