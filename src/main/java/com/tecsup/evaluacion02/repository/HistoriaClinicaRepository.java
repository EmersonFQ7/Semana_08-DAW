package com.tecsup.evaluacion02.repository;

import com.tecsup.evaluacion02.entity.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Integer> {
    // No se requiere nada adicional por ahora.
}