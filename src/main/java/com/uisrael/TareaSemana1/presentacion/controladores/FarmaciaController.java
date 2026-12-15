package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IFarmaciaUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.FarmaciaRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.FarmaciaResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IFarmaciaDtoMapper;

@RestController
@RequestMapping("/api/farmacias")
public class FarmaciaController {
    private final IFarmaciaUseCase farmaciaUseCase;
    private final IFarmaciaDtoMapper mapper;

    public FarmaciaController(IFarmaciaUseCase farmaciaUseCase, IFarmaciaDtoMapper mapper) {
        this.farmaciaUseCase = farmaciaUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FarmaciaResponseDTO crear(@Valid @RequestBody FarmaciaRequestDTO request) {
        return mapper.toResponseDto(farmaciaUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<FarmaciaResponseDTO> listar() {
        return farmaciaUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FarmaciaResponseDTO> buscarPorId(@PathVariable Long id) {
        return farmaciaUseCase.buscarPorId(id)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        farmaciaUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}