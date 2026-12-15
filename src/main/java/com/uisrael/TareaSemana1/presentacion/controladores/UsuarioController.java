package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IUsuarioUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.UsuarioRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.UsuarioResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IUsuarioDtoMapper;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final IUsuarioUseCase usuarioUseCase;
    private final IUsuarioDtoMapper mapper;

    public UsuarioController(IUsuarioUseCase usuarioUseCase, IUsuarioDtoMapper mapper) {
        this.usuarioUseCase = usuarioUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDTO crear(@Valid @RequestBody UsuarioRequestDTO request) {
        return mapper.toResponseDto(usuarioUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return usuarioUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable Long id) {
        return usuarioUseCase.buscarPorId(id)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}