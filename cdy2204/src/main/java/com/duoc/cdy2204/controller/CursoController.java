package com.duoc.cdy2204.controller;

import com.duoc.cdy2204.entity.Curso;
import com.duoc.cdy2204.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping
    public ResponseEntity<List<Curso>> listarCursos() {
        return ResponseEntity.ok(cursoService.listarCursos());
    }

    @PostMapping
    public ResponseEntity<Curso> agregarCurso(@RequestBody @Valid Curso curso) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.agregarCurso(curso));
    }
}
