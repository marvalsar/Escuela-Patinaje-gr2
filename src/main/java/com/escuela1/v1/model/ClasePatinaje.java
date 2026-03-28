package com.escuela1.v1.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "clases_patinaje")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClasePatinaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String nivel; // Ej: Principiante, Intermedio, Avanzado

    @Column(nullable = false, length = 100)
    private String horario; // Ej: Lunes y Miércoles 4PM

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id")
    private Usuario instructor;

    @ManyToMany
    @JoinTable(
        name = "clase_alumno",
        joinColumns = @JoinColumn(name = "clase_id"),
        inverseJoinColumns = @JoinColumn(name = "alumno_id")
    )
    private List<Usuario> alumnos;

    @Column(nullable = false)
    private Boolean isActive = true;
}
