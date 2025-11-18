package com.labchad.servicios;

import com.labchad.modelo.Experimento;

import java.util.List;

public interface ExperimentoService {

    void registrarExperimento(Experimento exp);

    List<Experimento> listarExperimentos();

    long contarExitosos();

    long contarFallidos();

    Experimento mayorDuracion();

    double promedioDuracion();

    double porcentajeExito();
}
