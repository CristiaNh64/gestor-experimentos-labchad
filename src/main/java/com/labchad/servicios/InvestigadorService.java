package com.labchad.servicios;

import com.labchad.modelo.Investigador;

import java.util.List;

public interface InvestigadorService {

    void agregarInvestigador(Investigador inv);

    Investigador buscarPorNombre(String nombre);

    List<Investigador> obtenerTodos();

    Investigador obtenerInvestigadorMasActivo();

    void exportarCSV(String path);
}
