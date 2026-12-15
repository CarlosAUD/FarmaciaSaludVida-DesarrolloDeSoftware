package com.uisrael.TareaSemana1.presentacion.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class InventarioLoteResponseDTO {
    private Long idLote;
    private FarmaciaResponseDTO farmacia;
    private ProductoResponseDTO producto;
    private String numeroLote;
    private LocalDate fechaVencimiento;
    private int stockActual;
    private int stockMinimo;
}