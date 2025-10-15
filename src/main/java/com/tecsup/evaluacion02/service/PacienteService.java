package com.tecsup.evaluacion02.service;

import com.tecsup.evaluacion02.entity.Estado;
import com.tecsup.evaluacion02.entity.Paciente;
import com.tecsup.evaluacion02.entity.HistoriaClinica;
import com.tecsup.evaluacion02.repository.PacienteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor // Inyecta los repositorios automáticamente
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    // ---------------------------------------------------------------------
    // RF2: REGISTRAR PACIENTE Y CREAR HISTORIA CLÍNICA (Transaccional)
    // ---------------------------------------------------------------------
    @Transactional
    public Paciente registrarPaciente(Paciente paciente) {
        // 1. Guardar el Paciente. Esto genera el idPaciente.
        paciente.setEstado(Estado.ACTIVO); // Asegurar que inicie ACTIVO
        Paciente nuevoPaciente = pacienteRepository.save(paciente);

        // 2. Crear la Historia Clinica con el ID del paciente (RF2).
        HistoriaClinica historiaClinica = new HistoriaClinica();
        // Usamos el ID generado, y la anotación @MapsId en HistoriaClinica se encarga
        // de hacer este ID la clave primaria/foránea en la tabla HistoriaClinica.
        historiaClinica.setIdHistoria(nuevoPaciente.getIdPaciente());
        historiaClinica.setPaciente(nuevoPaciente);
        historiaClinica.setFechaApertura(LocalDateTime.now());
        historiaClinica.setObservaciones("Historia creada automáticamente al registrar paciente.");

        // 3. Asociar la historia al paciente para el guardado en cascada
        // Esto aprovecha CascadeType.ALL definido en la entidad Paciente
        nuevoPaciente.setHistoriaClinica(historiaClinica);

        // Retornar el paciente con la historia asociada.
        return pacienteRepository.save(nuevoPaciente);
    }

    // ---------------------------------------------------------------------
    // RF1: Actualizar Paciente
    // ---------------------------------------------------------------------
    @Transactional
    public Paciente actualizarPaciente(Integer id, Paciente pacienteDetalles) {
        // Lógica de actualización parcial o total
        Optional<Paciente> pacienteOpt = pacienteRepository.findById(id);
        if (pacienteOpt.isPresent()) {
            Paciente paciente = pacienteOpt.get();
            // Solo actualizamos campos modificables
            paciente.setDni(pacienteDetalles.getDni());
            paciente.setNombres(pacienteDetalles.getNombres());
            paciente.setApellidos(pacienteDetalles.getApellidos());
            // ... otros campos
            return pacienteRepository.save(paciente);
        }
        // Manejo de error si no se encuentra (puede ser una excepción personalizada)
        throw new RuntimeException("Paciente no encontrado con ID: " + id);
    }

    // ---------------------------------------------------------------------
    // RF1: Consultar (Buscar todos)
    // ---------------------------------------------------------------------
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    // ---------------------------------------------------------------------
    // RF1: Desactivar Paciente (Modificar estado)
    // ---------------------------------------------------------------------
    @Transactional
    public Paciente desactivarPaciente(Integer id) {
        Optional<Paciente> pacienteOpt = pacienteRepository.findById(id);
        if (pacienteOpt.isPresent()) {
            Paciente paciente = pacienteOpt.get();
            paciente.setEstado(Estado.INACTIVO);
            return pacienteRepository.save(paciente);
        }
        throw new RuntimeException("Paciente no encontrado con ID: " + id);
    }
}