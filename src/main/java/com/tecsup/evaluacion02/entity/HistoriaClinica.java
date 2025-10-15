package com.tecsup.evaluacion02.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "historiaclinica")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoriaClinica {
    // Usamos @Id y @MapsId para indicar que el ID de la historia es el mismo que el ID del paciente.
    @Id
    private Integer idHistoria; // Será el mismo valor que idPaciente

    @Column(nullable = false)
    private LocalDateTime fechaApertura;

    @Column(columnDefinition = "TEXT")
    private String observaciones;
    // Relación One-to-One con Paciente.
    // @JoinColumn(name = "idPaciente") especifica la FK.
    // @MapsId indica que esta entidad usará la PK de la entidad relacionada (Paciente) como su propia PK/FK.
    @OneToOne
    @MapsId // Usa el mismo ID del Paciente. Es clave para la unicidad (RF2).
    @JoinColumn(name = "idPaciente")
    private Paciente paciente;

    @OneToMany(mappedBy = "historiaClinica", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<AntecedenteMedico> antecedentes;
}