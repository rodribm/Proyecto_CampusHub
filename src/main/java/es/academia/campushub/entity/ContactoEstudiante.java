package es.academia.campushub.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Ficha de contacto: como máximo UNA por estudiante y no puede existir sin él (RF09). */
// Anotación @Entity: Marca la clase como entidad persistente JPA.
@Entity
// Anotación @Table: Configura la tabla y sus restricciones o índices.
@Table(
        name = "contacto_estudiante",
        uniqueConstraints =
                // Anotación @UniqueConstraint: Impone unicidad en columnas seleccionadas.
        @UniqueConstraint(
                name = "uk_contacto_estudiante_estudiante",
                columnNames = "estudiante_id"))
// Anotación @Getter: Lombok genera los getters.
@Getter
// Anotación @Setter: Lombok genera los setters.
@Setter
// Anotación @NoArgsConstructor: Lombok genera constructor vacío requerido por JPA.
@NoArgsConstructor
// Ficha de contacto uno a uno asociada a un estudiante.
public class ContactoEstudiante {
    // Anotación @Id: Marca la clave primaria persistente.
    @Id
    // Anotación @GeneratedValue: Define cómo se genera el identificador.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Campo id: Identificador generado que sirve de clave primaria.
    private Long id;

    // unique = true garantiza "como máximo una ficha por estudiante" en la BD.
    //   ¿Qué pasa si se borra el estudiante? (cascada vs. impedirlo). Razonadlo.
    // Anotación @OneToOne: Define una asociación uno a uno.
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    // Anotación @JoinColumn: Indica la columna de clave foránea.
    @JoinColumn(name = "estudiante_id", nullable = false, unique = true)
    // Campo estudiante: Referencia al estudiante asociado a este dato.
    private Estudiante estudiante;

    // longitudes máximas; tutorLegal y telefono obligatorios (decidid el resto).
    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(name = "tutor_legal", nullable = false, length = 150)
    // Campo tutorLegal: Nombre de la persona tutora legal del estudiante.
    private String tutorLegal;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false, length = 20)
    // Campo telefono: Teléfono de contacto del tutor legal.
    private String telefono;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(length = 254)
    // Campo email: Correo usado como dato de contacto e identificador único donde se exige.
    private String email;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(nullable = false)
    // Campo autorizado: Indica si existe autorización para participar.
    private Boolean autorizado;

    // Anotación @Column: Configura la columna y sus restricciones.
    @Column(name = "fecha_autorizacion")
    // Campo fechaAutorizacion: Fecha de la autorización, opcional.
    private LocalDate fechaAutorizacion;
}
