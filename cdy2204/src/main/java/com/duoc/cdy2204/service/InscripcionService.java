package com.duoc.cdy2204.service;

import com.duoc.cdy2204.dto.CursoDetalleDTO;
import com.duoc.cdy2204.dto.InscripcionRequestDTO;
import com.duoc.cdy2204.dto.InscripcionResponseDTO;
import com.duoc.cdy2204.entity.Curso;
import com.duoc.cdy2204.entity.Inscripcion;
import com.duoc.cdy2204.repository.CursoRepository;
import com.duoc.cdy2204.repository.InscripcionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final CursoRepository cursoRepository;

    public InscripcionResponseDTO inscribir(InscripcionRequestDTO request) {
        List<Curso> cursos = cursoRepository.findAllById(request.getCursoIds());

        if (cursos.size() != request.getCursoIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uno o más cursos no encontrados");
        }

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setNombreEstudiante(request.getNombreEstudiante());
        inscripcion.setFechaInscripcion(LocalDateTime.now());
        inscripcion.setCursos(cursos);

        inscripcion = inscripcionRepository.save(inscripcion);

        List<CursoDetalleDTO> cursoDetalles = cursos.stream()
                .map(c -> new CursoDetalleDTO(c.getNombre(), c.getCosto()))
                .toList();

        Double total = cursos.stream()
                .mapToDouble(Curso::getCosto)
                .sum();

        return new InscripcionResponseDTO(
                inscripcion.getId(),
                inscripcion.getNombreEstudiante(),
                inscripcion.getFechaInscripcion(),
                cursoDetalles,
                total
        );
    }
}
