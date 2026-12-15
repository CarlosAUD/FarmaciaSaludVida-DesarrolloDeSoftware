package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IPedidoUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.PedidoRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.PedidoResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IPedidoDtoMapper;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final IPedidoUseCase pedidoUseCase;
    private final IPedidoDtoMapper mapper;

    public PedidoController(IPedidoUseCase pedidoUseCase, IPedidoDtoMapper mapper) {
        this.pedidoUseCase = pedidoUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponseDTO registrar(@Valid @RequestBody PedidoRequestDTO request) {
        return mapper.toResponseDto(pedidoUseCase.registrarPedido(mapper.toDomain(request)));
    }

    @GetMapping
    public List<PedidoResponseDTO> listar() {
        return pedidoUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/estado/{estado}")
    public List<PedidoResponseDTO> listarPorEstado(@PathVariable String estado) {
        return pedidoUseCase.listarPorEstado(estado)
                .stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedidoUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}