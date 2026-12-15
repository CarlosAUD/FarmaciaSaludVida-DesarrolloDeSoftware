package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IProductoUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.ProductoRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.ProductoResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IProductoDtoMapper;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final IProductoUseCase productoUseCase;
    private final IProductoDtoMapper mapper;

    public ProductoController(IProductoUseCase productoUseCase, IProductoDtoMapper mapper) {
        this.productoUseCase = productoUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoResponseDTO crear(@Valid @RequestBody ProductoRequestDTO request) {
        return mapper.toResponseDto(productoUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ProductoResponseDTO> listar() {
        return productoUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/codigo/{codigoBarras}")
    public ResponseEntity<ProductoResponseDTO> buscarPorCodigo(@PathVariable String codigoBarras) {
        return productoUseCase.buscarPorCodigoBarras(codigoBarras)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}