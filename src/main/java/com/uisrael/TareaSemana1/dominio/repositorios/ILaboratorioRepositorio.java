package com.uisrael.TareaSemana1.dominio.repositorios;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;

public interface ILaboratorioRepositorio {
    Laboratorio guardar(Laboratorio laboratorio);
    Optional<Laboratorio> buscarPorId(Long idLaboratorio);
    List<Laboratorio> listarTodos();
    void eliminar(Long idLaboratorio);
}