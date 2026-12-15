package com.uisrael.TareaSemana1.dominio.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.InventarioLote;

public interface IInventarioLoteRepositorio {
    InventarioLote guardar(InventarioLote lote);
    Optional<InventarioLote> buscarPorId(Long idLote);
    List<InventarioLote> listarPorFarmacia(Long idFarmacia);
    List<InventarioLote> listarProximosACaducar(LocalDate fechaLimite);
    List<InventarioLote> listarTodos();
    void eliminar(Long idLote);
}