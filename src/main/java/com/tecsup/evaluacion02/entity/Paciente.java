package com.tecsup.evaluacion02.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "paciente")
@Data // Genera getters, setters, toString, equals y hashCode (Lombok)
@NoArgsConstructor // Constructor sin argumentos (Lombok)
@AllArgsConstructor // Constructor con todos los argumentos (Lombok)
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPaciente")
    private Integer idPaciente;

    @Column(unique = true, nullable = false, length = 15)
    private String dni;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Sexo sexo; // Usaremos un Enum para restringir valores (M, F, O)

    private String direccion;
    private String telefono;
    private String correo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Estado estado; // Usaremos un Enum para (ACTIVO/INACTIVO)

    // RF2: Relación One-to-One con HistoriaClinica.
    // Mapeada por el campo 'paciente' en la clase HistoriaClinica.
    // orphanRemoval = true asegura que si se elimina el paciente, se elimina la historia.
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private HistoriaClinica historiaClinica;
}