package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.ILaboratorioUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.LaboratorioRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.LaboratorioResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.ILaboratorioDtoMapper;

@RestController
@RequestMapping("/api/laboratorios")
public class LaboratorioController {
    private final ILaboratorioUseCase laboratorioUseCase;
    private final ILaboratorioDtoMapper mapper;

    public LaboratorioController(ILaboratorioUseCase laboratorioUseCase, ILaboratorioDtoMapper mapper) {
        this.laboratorioUseCase = laboratorioUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LaboratorioResponseDTO crear(@Valid @RequestBody LaboratorioRequestDTO request) {
        return mapper.toResponseDto(laboratorioUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<LaboratorioResponseDTO> listar() {
        return laboratorioUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        laboratorioUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}