package com.labchad.servicios;

import com.labchad.modelo.Investigador;
import com.labchad.modelo.Experimento;

public class ReporteServiceImpl implements ReporteService {

    private final ExperimentoService experimentoService;
    private final InvestigadorService investigadorService;

    public ReporteServiceImpl(ExperimentoService experimentoService,
                              InvestigadorService investigadorService) {
        this.experimentoService = experimentoService;
        this.investigadorService = investigadorService;
    }

    @Override
    public void generarReporteBasico() {
        System.out.println("=== REPORTE DEL LABORATORIO CHAD ===");
        System.out.println("Total experimentos: " + experimentoService.listarExperimentos().size());
        System.out.println("Éxitos: " + experimentoService.contarExitosos());
        System.out.println("Fallos: " + experimentoService.contarFallidos());
        System.out.println("Promedio de duración: " + experimentoService.promedioDuracion() + " min");
        System.out.println("Porcentaje de éxito global: " + experimentoService.porcentajeExito() + " %");

        Experimento masLargo = experimentoService.mayorDuracion();
        if (masLargo != null) {
            System.out.println("Experimento de mayor duración: " + masLargo);
        } else {
            System.out.println("No hay experimentos registrados.");
        }

        Investigador masActivo = investigadorService.obtenerInvestigadorMasActivo();
        if (masActivo != null) {
            System.out.println("Investigador con más experimentos: " + masActivo);
        } else {
            System.out.println("No hay investigadores registrados.");
        }
    }
}
