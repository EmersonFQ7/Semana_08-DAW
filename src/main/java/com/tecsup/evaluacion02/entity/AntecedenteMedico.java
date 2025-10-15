package com.tecsup.evaluacion02.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "antecedentemedico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AntecedenteMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAntecedente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAntecedente tipo; // Usaremos un Enum para (ALERGIA, ENFERMEDAD_PREVIA, etc.)

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descripcion;

    // Relación Many-to-One con HistoriaClinica (Muchos antecedentes pertenecen a una historia).
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idHistoria", nullable = false)
    @JsonBackReference
    private HistoriaClinica historiaClinica;
}