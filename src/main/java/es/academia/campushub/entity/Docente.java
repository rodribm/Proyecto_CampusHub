package es.academia.campushub.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(
        name = "docente",
        indexes = @Index(name = "idx_docente_departamento", columnList = "departamento_id"))
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Declara entidad JPA Docente y su responsabilidad en la aplicación.
public class Docente {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // TODO(A): nombre y apellidos obligatorios y con longitud máxima razonada.
    //   Pista: @Column(nullable = false, length = ...)
    // resulto:
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 100)
    // Campo nombre: Nombre visible del elemento.
    private String nombre;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 100)
    // Campo apellidos: Apellidos de la persona.
    private String apellidos;

    // TODO(A): email obligatorio, longitud máxima (254 es el máximo de un correo) y ÚNICO.
    // resulto:
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 254, unique = true)
    // Campo email: Correo usado como dato de contacto e identificador único donde se exige.
    private String email;

    // TODO(A): ¿por qué LAZY? ¿Qué debe pasar al borrar un departamento que tiene docentes?
    //   (sin cascada, la FK lo impide: razonadlo en el documento de decisiones).
    // Anotación @ManyToOne: Define una relación donde muchas filas apuntan a una entidad.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "departamento_id", nullable = false)
    // Campo departamento: Departamento al que pertenece el docente.
    private Departamento departamento;
}
