package com.tecsup.evaluacion02.controller;

import com.tecsup.evaluacion02.entity.AntecedenteMedico;
import com.tecsup.evaluacion02.service.AntecedenteMedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/antecedentes")
@RequiredArgsConstructor
public class AntecedenteController {

    private final AntecedenteMedicoService antecedenteService;

    // RF3: Registrar un nuevo antecedente a una Historia Clínica existente
    // Se espera que el body incluya la descripción y el tipo (ALERGIA, CIRUGIA, etc.)
    // Y el ID de la historia clínica se pasa por la URL
    @PostMapping("/{idHistoria}")
    public ResponseEntity<AntecedenteMedico> registrar(
            @PathVariable Integer idHistoria,
            @RequestBody AntecedenteMedico antecedente) {
        try {
            AntecedenteMedico nuevoAntecedente = antecedenteService.registrarAntecedente(idHistoria, antecedente);
            return new ResponseEntity<>(nuevoAntecedente, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Error si la Historia Clínica no existe
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
}