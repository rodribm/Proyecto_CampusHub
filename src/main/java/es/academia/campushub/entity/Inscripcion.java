package es.academia.campushub.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA que materializa la relación muchos-a-muchos entre estudiantes y actividades. Incluye
 * fecha de inscripción y una restricción única que impide duplicados.
 */

// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(
        name = "inscripcion",
        uniqueConstraints =
                // Anotación @UniqueConstraint: Impone unicidad en columnas seleccionadas.
        @UniqueConstraint(
                name = "uk_inscripcion_actividad_estudiante",
                columnNames = {"actividad_id", "estudiante_id"}),
        indexes = {
                // Anotación @Index: Declara un índice que acelera consultas.
                @Index(name = "idx_inscripcion_estudiante", columnList = "estudiante_id"),
                // Anotación @Index: Declara un índice que acelera consultas.
                @Index(name = "idx_inscripcion_actividad", columnList = "actividad_id")
        })
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Entidad de unión actividad-estudiante que conserva fecha de inscripción.
public class Inscripcion {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // Anotación @ManyToOne: Define una relación donde muchas filas apuntan a una entidad.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "actividad_id", nullable = false)
    // Campo actividad: Referencia a la actividad asociada a este dato.
    private Actividad actividad;

    // Anotación @ManyToOne: Define una relación donde muchas filas apuntan a una entidad.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "estudiante_id", nullable = false)
    // Campo estudiante: Referencia al estudiante asociado a este dato.
    private Estudiante estudiante;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(name = "fecha_inscripcion", nullable = false)
    // Campo fechaInscripcion: Momento en que se registró la inscripción.
    private LocalDateTime fechaInscripcion;
}

// Prevención de duplicados (RF04): Hemos añadido una restricción UNIQUE multicomlumna
// (actividad_id, estudiante_id). Esta es la verdadera red de seguridad.
// Si dos hilos en Java intentan inscribir al mismo estudiante a la vez y logran pasar el if
// (yaInscrito), la base de datos lanzará una DataIntegrityViolationException (que tu controlador
// convertirá en un HTTP 409).
//
// Diseño de índices y la respuesta al TODO:
// No hace falta un índice extra para actividad_id. PostgreSQL, al crear la restricción UNIQUE
// (actividad_id, estudiante_id), crea automáticamente un índice B-Tree subyacente.
// Como los índices B-Tree se leen de izquierda a derecha, cualquier búsqueda que filtre por
// actividad_id (para sacar la lista de participantes) usará ese índice gratis.
// Sin embargo, si buscamos el historial de un alumno (filtrando solo por estudiante_id), el índice
// compuesto no sirve.
// Por eso, hemos creado explícitamente el índice secundario idx_inscripcion_estudiante.
