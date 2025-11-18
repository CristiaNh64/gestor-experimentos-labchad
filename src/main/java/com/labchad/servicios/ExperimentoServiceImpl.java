package com.labchad.servicios;

import com.labchad.modelo.Experimento;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ExperimentoServiceImpl implements ExperimentoService {

    private List<Experimento> experimentos = new ArrayList<>();

    @Override
    public void registrarExperimento(Experimento exp) {
        if (exp == null) return;
        experimentos.add(exp);
    }

    @Override
    public List<Experimento> listarExperimentos() {
        return experimentos;
    }

    @Override
    public long contarExitosos() {
        return experimentos.stream()
                .filter(Experimento::isExito)
                .count();
    }

    @Override
    public long contarFallidos() {
        return experimentos.stream()
                .filter(e -> !e.isExito())
                .count();
    }

    @Override
    public Experimento mayorDuracion() {
        return experimentos.stream()
                .max(Comparator.comparingInt(Experimento::getDuracionMin))
                .orElse(null);
    }

    @Override
    public double promedioDuracion() {
        return experimentos.stream()
                .mapToInt(Experimento::getDuracionMin)
                .average()
                .orElse(0);
    }

    @Override
    public double porcentajeExito() {
        if (experimentos.isEmpty()) return 0;
        return contarExitosos() * 100.0 / experimentos.size();
    }
}
