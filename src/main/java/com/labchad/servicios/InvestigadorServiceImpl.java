package com.labchad.servicios;

import com.labchad.modelo.Investigador;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InvestigadorServiceImpl implements InvestigadorService {

    private List<Investigador> investigadores = new ArrayList<>();

    @Override
    public void agregarInvestigador(Investigador inv) {
        if (inv == null) return;
        investigadores.add(inv);
    }

    @Override
    public Investigador buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        return investigadores.stream()
                .filter(i -> i.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Investigador> obtenerTodos() {
        return investigadores;
    }

    @Override
    public Investigador obtenerInvestigadorMasActivo() {
        return investigadores.stream()
                .max(Comparator.comparingInt(Investigador::getCantidadExperimentos))
                .orElse(null);
    }

    @Override
    public void exportarCSV(String path) {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write("nombre,edad,cantidad_experimentos\n");
            for (Investigador inv : investigadores) {
                writer.write(inv.getNombre() + "," +
                             inv.getEdad() + "," +
                             inv.getCantidadExperimentos() + "\n");
            }
            System.out.println("CSV exportado correctamente en: " + path);
        } catch (IOException e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }
}
