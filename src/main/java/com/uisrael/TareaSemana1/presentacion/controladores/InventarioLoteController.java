package com.uisrael.TareaSemana1.presentacion.controladores;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.uisrael.TareaSemana1.aplicacion.casosuso.entrada.IInventarioLoteUseCase;
import com.uisrael.TareaSemana1.presentacion.dto.InventarioLoteRequestDTO;
import com.uisrael.TareaSemana1.presentacion.dto.InventarioLoteResponseDTO;
import com.uisrael.TareaSemana1.presentacion.mapeadores.IInventarioLoteDtoMapper;

@RestController
@RequestMapping("/api/lotes")
public class InventarioLoteController {
    private final IInventarioLoteUseCase loteUseCase;
    private final IInventarioLoteDtoMapper mapper;

    public InventarioLoteController(IInventarioLoteUseCase loteUseCase, IInventarioLoteDtoMapper mapper) {
        this.loteUseCase = loteUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventarioLoteResponseDTO registrar(@Valid @RequestBody InventarioLoteRequestDTO request) {
        return mapper.toResponseDto(loteUseCase.registrarLote(mapper.toDomain(request)));
    }

    @GetMapping
    public List<InventarioLoteResponseDTO> listar() {
        return loteUseCase.listarTodos()
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/farmacia/{idFarmacia}")
    public List<InventarioLoteResponseDTO> listarPorFarmacia(@PathVariable Long idFarmacia) {
        return loteUseCase.listarPorFarmacia(idFarmacia)
                .stream().map(mapper::toResponseDto).toList();
    }

    @GetMapping("/proximos-caducar")
    public List<InventarioLoteResponseDTO> listarProximosACaducar(@RequestParam(defaultValue = "30") int dias) {
        return loteUseCase.listarProximosACaducar(dias)
                .stream().map(mapper::toResponseDto).toList();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        loteUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}