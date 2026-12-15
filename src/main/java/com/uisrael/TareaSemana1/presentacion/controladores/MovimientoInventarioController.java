package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IMovimientoInventarioUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.MovimientoInventarioRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.MovimientoInventarioResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IMovimientoInventarioDtoMapper;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoInventarioController {
    private final IMovimientoInventarioUseCase movimientoUseCase;
    private final IMovimientoInventarioDtoMapper mapper;

    public MovimientoInventarioController(IMovimientoInventarioUseCase movimientoUseCase, IMovimientoInventarioDtoMapper mapper) {
        this.movimientoUseCase = movimientoUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimientoInventarioResponseDTO registrar(@Valid @RequestBody MovimientoInventarioRequestDTO request) {
        return mapper.toResponseDto(movimientoUseCase.registrarMovimiento(mapper.toDomain(request)));
    }

    @GetMapping
    public List<MovimientoInventarioResponseDTO> listar() {
        return movimientoUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/lote/{idLote}")
    public List<MovimientoInventarioResponseDTO> listarPorLote(@PathVariable Long idLote) {
        return movimientoUseCase.listarPorLote(idLote)
                .stream().map(mapper::toResponseDto).toList();
    }
}