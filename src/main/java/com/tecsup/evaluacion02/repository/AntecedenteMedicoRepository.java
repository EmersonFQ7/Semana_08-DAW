package com.tecsup.evaluacion02.repository;

import com.tecsup.evaluacion02.entity.AntecedenteMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AntecedenteMedicoRepository extends JpaRepository<AntecedenteMedico, Integer> {
    // Puedes buscar antecedentes por el ID de la historia:
    // List<AntecedenteMedico> findByHistoriaClinica_IdHistoria(Integer idHistoria);
}
