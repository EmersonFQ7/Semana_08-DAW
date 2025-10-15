package com.tecsup.evaluacion02.service;

import com.tecsup.evaluacion02.entity.AntecedenteMedico;
import com.tecsup.evaluacion02.entity.HistoriaClinica;
import com.tecsup.evaluacion02.repository.AntecedenteMedicoRepository;
import com.tecsup.evaluacion02.repository.HistoriaClinicaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AntecedenteMedicoService {

    private final AntecedenteMedicoRepository antecedenteRepository;
    private final HistoriaClinicaRepository historiaClinicaRepository;

    // ---------------------------------------------------------------------
    // RF3: Registrar Antecedente Asociado a Historia Clínica
    // ---------------------------------------------------------------------
    @Transactional
    public AntecedenteMedico registrarAntecedente(Integer idHistoria, AntecedenteMedico antecedente) {
        // 1. Verificar que la Historia Clínica exista
        HistoriaClinica historia = historiaClinicaRepository.findById(idHistoria)
                .orElseThrow(() -> new RuntimeException("Historia Clínica no encontrada con ID: " + idHistoria));

        // 2. Asociar el antecedente a la historia
        antecedente.setHistoriaClinica(historia);

        // 3. Guardar el antecedente
        return antecedenteRepository.save(antecedente);
    }
}