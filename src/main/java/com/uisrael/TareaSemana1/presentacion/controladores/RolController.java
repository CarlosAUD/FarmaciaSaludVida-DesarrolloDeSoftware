package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IRolUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.RolRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.RolResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IRolDtoMapper;

@RestController
@RequestMapping("/api/roles")
public class RolController {
    private final IRolUseCase rolUseCase;
    private final IRolDtoMapper mapper;

    public RolController(IRolUseCase rolUseCase, IRolDtoMapper mapper) {
        this.rolUseCase = rolUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RolResponseDTO crear(@Valid @RequestBody RolRequestDTO request) {
        return mapper.toResponseDto(rolUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<RolResponseDTO> listar() {
        return rolUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolResponseDTO> buscarPorId(@PathVariable Long id) {
        return rolUseCase.buscarPorId(id)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        rolUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}