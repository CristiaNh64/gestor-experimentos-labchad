package com.labchad.modelo;

public abstract class Experimento {

    protected String nombre;
    protected int duracionMin;
    protected boolean exito;

    public Experimento(String nombre, int duracionMin, boolean exito) {
        this.nombre = nombre;
        this.duracionMin = duracionMin;
        this.exito = exito;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public boolean isExito() {
        return exito;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nombre +
                " | Duración: " + duracionMin + " min" +
                " | Resultado: " + (exito ? "Éxito" : "Fallo");
    }
}
