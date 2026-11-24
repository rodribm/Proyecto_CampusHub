package es.academia.campushub.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA del grupo educativo. Cada grupo tiene nombre, nivel y una referencia obligatoria al
 * docente tutor.
 */

// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(name = "grupo", indexes = @Index(name = "idx_grupo_tutor", columnList = "tutor_docente_id"))
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Declara entidad JPA Grupo y su responsabilidad en la aplicación.
public class Grupo {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // TODO(A): nombre y nivel obligatorios con longitud máxima.
    //   ¿Debe ser único el nombre del grupo? Decidid y justificadlo (la rúbrica no lo exige).
    // resulto:
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 50)
    // Campo nombre: Nombre visible del elemento.
    private String nombre;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 50)
    // Campo nivel: Dato o dependencia que esta clase mantiene para ejecutar su responsabilidad.
    private String nivel;

    // TODO(A): decidid si el tutor es obligatorio (la rúbrica dice que cada grupo "dispone de"
    // docente tutor).
    // Anotación @ManyToOne: Define una relación donde muchas filas apuntan a una entidad.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "tutor_docente_id", nullable = false)
    // Campo tutor: Docente que tutoriza el grupo.
    private Docente tutor;
}
