package com.duoc.cdy2204.controller;

import com.duoc.cdy2204.dto.InscripcionRequestDTO;
import com.duoc.cdy2204.dto.InscripcionResponseDTO;
import com.duoc.cdy2204.service.InscripcionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inscripciones")
@RequiredArgsConstructor
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @PostMapping
    public ResponseEntity<InscripcionResponseDTO> inscribir(@RequestBody @Valid InscripcionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inscripcionService.inscribir(request));
    }
}
