package es.academia.campushub.mapper;

import es.academia.campushub.controller.dto.*;
import es.academia.campushub.entity.*;

// Convierte entidades de personas y organización a DTO.
public final class PersonasMapper {
    // Constructor: recibe e inicializa las dependencias o valores iniciales de esta clase.
    private PersonasMapper() {}

    // Convierte el modelo persistente al DTO público de la API.
    public static DepartamentoResponse toResponse(Departamento d) {
        return new DepartamentoResponse(d.getId(), d.getNombre());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static DocenteResponse toResponse(Docente d) {
        return new DocenteResponse(
                d.getId(), d.getNombre(), d.getApellidos(), d.getEmail(), d.getDepartamento().getId());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static GrupoResponse toResponse(Grupo g) {
        return new GrupoResponse(g.getId(), g.getNombre(), g.getNivel(), g.getTutor().getId());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static EstudianteResponse toResponse(Estudiante e) {
        return new EstudianteResponse(
                e.getId(),
                e.getNombre(),
                e.getApellidos(),
                e.getEmail(),
                e.getFechaNacimiento().toString(),
                e.getGrupo().getId());
    }

    // Convierte el modelo persistente al DTO público de la API.
    public static ContactoResponse toResponse(ContactoEstudiante c) {
        return new ContactoResponse(
                c.getEstudiante().getId(),
                c.getTutorLegal(),
                c.getTelefono(),
                c.getEmail(),
                c.getAutorizado(),
                c.getFechaAutorizacion() == null ? null : c.getFechaAutorizacion().toString());
    }
}
