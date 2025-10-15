package com.tecsup.evaluacion02.controller;

import com.tecsup.evaluacion02.entity.Paciente;
import com.tecsup.evaluacion02.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;

    // RF1, RF2: Registrar nuevo paciente (con Historia Clínica automática)
    @PostMapping
    public ResponseEntity<Paciente> registrar(@RequestBody Paciente paciente) {
        try {
            Paciente nuevoPaciente = pacienteService.registrarPaciente(paciente);
            return new ResponseEntity<>(nuevoPaciente, HttpStatus.CREATED);
        } catch (Exception e) {
            // Manejo de errores de DNI duplicado o validación.
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    // RF1: Listar todos los pacientes
    @GetMapping
    public List<Paciente> listar() {
        return pacienteService.listarTodos();
    }

    // RF1: Actualizar paciente
    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Integer id, @RequestBody Paciente pacienteDetalles) {
        try {
            Paciente pacienteActualizado = pacienteService.actualizarPaciente(id, pacienteDetalles);
            return ResponseEntity.ok(pacienteActualizado);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // RF1: Desactivar paciente (Cambiar estado)
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<Paciente> desactivar(@PathVariable Integer id) {
        try {
            Paciente pacienteDesactivado = pacienteService.desactivarPaciente(id);
            return ResponseEntity.ok(pacienteDesactivado);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}