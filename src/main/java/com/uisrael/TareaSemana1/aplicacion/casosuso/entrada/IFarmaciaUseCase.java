package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;

public interface IFarmaciaUseCase {
    Farmacia crear(Farmacia farmacia);
    Optional<Farmacia> buscarPorId(Long idFarmacia);
    List<Farmacia> listarTodos();
    void eliminar(Long idFarmacia);
}