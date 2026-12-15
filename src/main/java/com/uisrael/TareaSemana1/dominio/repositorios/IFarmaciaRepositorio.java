package com.uisrael.TareaSemana1.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Farmacia;

public interface IFarmaciaRepositorio {
    Farmacia guardar(Farmacia farmacia);
    Optional<Farmacia> buscarPorId(Long idFarmacia);
    List<Farmacia> listarTodos();
    void eliminar(Long idFarmacia);
}