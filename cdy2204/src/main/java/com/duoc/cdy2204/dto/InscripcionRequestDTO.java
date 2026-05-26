package com.duoc.cdy2204.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class InscripcionRequestDTO {

    @NotBlank
    private String nombreEstudiante;

    @NotEmpty
    private List<Long> cursoIds;
}
