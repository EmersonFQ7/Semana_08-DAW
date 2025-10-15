package com.tecsup.evaluacion02.repository;

import com.tecsup.evaluacion02.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
    // Puedes añadir métodos personalizados si los necesitas, ej:
    // List<Paciente> findByEstado(Estado estado);
}