package com.labchad.modelo;

public class ExperimentoQuimico extends Experimento {

    private String tipoReactivo;
    private Investigador investigador;

    public ExperimentoQuimico(String nombre, int duracionMin, boolean exito,
                              String tipoReactivo, Investigador investigador) {
        super(nombre, duracionMin, exito);
        this.tipoReactivo = tipoReactivo;
        this.investigador = investigador;
    }

    public String getTipoReactivo() {
        return tipoReactivo;
    }

    public Investigador getInvestigador() {
        return investigador;
    }

    @Override
    public String getTipo() {
        return "Químico";
    }
}
