package com.uisrael.TareaSemana1.aplicacion.casosuso.entrada;

import java.util.List;
import java.util.Optional;
import com.uisrael.TareaSemana1.dominio.entidades.Laboratorio;

public interface ILaboratorioUseCase {
    Laboratorio crear(Laboratorio laboratorio);
    Optional<Laboratorio> buscarPorId(Long idLaboratorio);
    List<Laboratorio> listarTodos();
    void eliminar(Long idLaboratorio);
}