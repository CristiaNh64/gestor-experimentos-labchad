package com.labchad.modelo;

import java.util.List;

public class ExperimentoFisico extends Experimento {

    private String instrumento;
    private List<Investigador> investigadores;

    public ExperimentoFisico(String nombre, int duracionMin, boolean exito,
                             String instrumento, List<Investigador> investigadores) {
        super(nombre, duracionMin, exito);
        this.instrumento = instrumento;
        this.investigadores = investigadores;
    }

    public String getInstrumento() {
        return instrumento;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    @Override
    public String getTipo() {
        return "Físico";
    }
}
