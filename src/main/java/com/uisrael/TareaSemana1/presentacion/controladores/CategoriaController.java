package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.ICategoriaUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.CategoriaRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.CategoriaResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.ICategoriaDtoMapper;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final ICategoriaUseCase categoriaUseCase;
    private final ICategoriaDtoMapper mapper;

    public CategoriaController(ICategoriaUseCase categoriaUseCase, ICategoriaDtoMapper mapper) {
        this.categoriaUseCase = categoriaUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaResponseDTO crear(@Valid @RequestBody CategoriaRequestDTO request) {
        return mapper.toResponseDto(categoriaUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<CategoriaResponseDTO> listar() {
        return categoriaUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}