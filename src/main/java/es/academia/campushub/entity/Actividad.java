package es.academia.campushub.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Añade una condición CHECK a las filas persistidas.
// Anotación @Check: Añade una condición CHECK para validar filas persistidas.
@org.hibernate.annotations.Check(
        name = "ck_actividad_tipo_y_aforo",
        constraints = "max_participantes > 0 AND tipo IN ('TALLER', 'CHARLA', 'VISITA', 'JORNADA')")
// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(
        name = "actividad",
        indexes = @Index(name = "idx_actividad_docente", columnList = "docente_id"))
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Entidad relacional de actividad, aforo, responsable y etiquetas.
public class Actividad {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 150)
    // Campo titulo: Dato o dependencia que esta clase mantiene para ejecutar su responsabilidad.
    private String titulo;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(columnDefinition = "text", nullable = false)
    // Campo descripcion: Dato o dependencia que esta clase mantiene para ejecutar su responsabilidad.
    private String descripcion;

    // Declara entidad JPA TipoActividad y su responsabilidad en la aplicación.
    public enum TipoActividad {
        TALLER,
        CHARLA,
        VISITA,
        JORNADA
    }

    // Anotación @Enumerated: Define la representación persistente del enum.
    @Enumerated(EnumType.STRING)
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 20)
    // Campo tipo: Tipo o categoría del registro.
    private TipoActividad tipo;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(name = "fecha_prevista", nullable = false)
    // Campo fechaPrevista: Fecha prevista de celebración de la actividad.
    private LocalDate fechaPrevista;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(name = "max_participantes", nullable = false)
    // Campo maxParticipantes: Aforo máximo permitido para la actividad.
    private Integer maxParticipantes;

    // Anotación @ManyToOne: Define una relación donde muchas filas apuntan a una entidad.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "docente_id", nullable = false)
    // Campo docente: Docente responsable o relación con el docente.
    private Docente docente;

    // Anotación @ManyToMany: Define una relación muchos a muchos.
    @ManyToMany(fetch = FetchType.LAZY)
    // Anotación @JoinTable: Configura la tabla intermedia de la relación.
    @JoinTable(
            name = "actividad_etiqueta",
            joinColumns = @JoinColumn(name = "actividad_id", nullable = false),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id", nullable = false),
            uniqueConstraints =
                    // Anotación @UniqueConstraint: Impone unicidad en columnas seleccionadas.
            @UniqueConstraint(
                    name = "uk_actividad_etiqueta",
                    columnNames = {"actividad_id", "etiqueta_id"}),
            indexes = @Index(name = "idx_actividad_etiqueta_etiqueta", columnList = "etiqueta_id"))
    // Campo etiquetas: Repositorio de etiquetas.
    private Set<Etiqueta> etiquetas = new HashSet<>();
}
// Restricción de aforo (RF03): Hemos aplicado @org.hibernate.annotations.Check(constraints =
// "max_participantes > 0") a nivel de clase.
// Esto garantiza en el motor de base de datos que ninguna vía (ni siquiera inserciones manuales en
// SQL) pueda crear actividades con aforo cero o negativo.

// Textos y longitudes: título se ha limitado a 150 caracteres, mientras que para descripción hemos
// usado columnDefinition = "text" para saltarnos el límite de 255 de los VARCHAR tradicionales,
// descartando @Lob porque en PostgreSQL el tipo nativo text es más eficiente y fácil de consultar.

// Tipo de Actividad: Aunque se podía dejar como String y validarlo a mano, hemos optado por crear
// el enumerado interno TipoActividad y mapearlo a la BD con @Enumerated(EnumType.STRING).
// Motivo: Garantiza la seguridad de tipos en Java y MapStruct hace la conversión automática a
// String en los DTOs sin tener que tocar nada más.
