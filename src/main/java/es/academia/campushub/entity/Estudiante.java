package es.academia.campushub.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA del estudiante. Su grupo es obligatorio; el correo es único y los índices ayudan a
 * consultar estudiantes por grupo.
 */
// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(
        name = "estudiante",
        indexes = @Index(name = "idx_estudiante_grupo", columnList = "grupo_id"))
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Declara entidad JPA Estudiante y su responsabilidad en la aplicación.
public class Estudiante {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // TODO(A): nombre y apellidos obligatorios con longitud máxima razonada.
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 100)
    // Campo nombre: Nombre visible del elemento.
    private String nombre;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 150)
    // Campo apellidos: Apellidos de la persona.
    private String apellidos;

    // TODO(A): email obligatorio, longitud máxima y ÚNICO.
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 254, unique = true)
    // Campo email: Correo usado como dato de contacto e identificador único donde se exige.
    private String email;

    // TODO(A): obligatoria y anterior a hoy.
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(name = "fecha_nacimiento", nullable = false)
    // Campo fechaNacimiento: Fecha de nacimiento validada por servicio y base de datos.
    private LocalDate fechaNacimiento;

    // TODO(A): índice en grupo_id (consultas por grupo) y decidid el borrado de grupos con alumnos.
    // Anotación @ManyToOne: Define una relación donde muchas filas apuntan a una entidad.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "grupo_id", nullable = false)
    // Campo grupo: Grupo educativo al que pertenece el estudiante.
    private Grupo grupo;
}
