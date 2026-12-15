package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IClienteUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.ClienteRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.ClienteResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IClienteDtoMapper;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final IClienteUseCase clienteUseCase;
    private final IClienteDtoMapper mapper;

    public ClienteController(IClienteUseCase clienteUseCase, IClienteDtoMapper mapper) {
        this.clienteUseCase = clienteUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponseDTO crear(@Valid @RequestBody ClienteRequestDTO request) {
        return mapper.toResponseDto(clienteUseCase.crear(mapper.toDomain(request)));
    }

    @GetMapping
    public List<ClienteResponseDTO> listar() {
        return clienteUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/identificacion/{identificacion}")
    public ResponseEntity<ClienteResponseDTO> buscarPorIdentificacion(@PathVariable String identificacion) {
        return clienteUseCase.buscarPorIdentificacion(identificacion)
                .map(mapper::toResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}