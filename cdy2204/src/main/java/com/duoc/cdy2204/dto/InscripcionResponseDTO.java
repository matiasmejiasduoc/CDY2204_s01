package com.duoc.cdy2204.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class InscripcionResponseDTO {

    private Long inscripcionId;
    private String nombreEstudiante;
    private LocalDateTime fechaInscripcion;
    private List<CursoDetalleDTO> cursos;
    private Double totalAPagar;
}
