package com.labchad.app;

import com.labchad.modelo.*;
import com.labchad.servicios.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        InvestigadorService investigadorService = new InvestigadorServiceImpl();
        ExperimentoService experimentoService = new ExperimentoServiceImpl();
        ReporteService reporteService = new ReporteServiceImpl(experimentoService, investigadorService);

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== GESTOR DE EXPERIMENTOS - LABORATORIO CHAD ===");
            System.out.println("1. Registrar investigador");
            System.out.println("2. Registrar experimento");
            System.out.println("3. Listar experimentos");
            System.out.println("4. Ver estadísticas rápidas");
            System.out.println("5. Exportar investigadores a CSV");
            System.out.println("6. Generar reporte completo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            while (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarInvestigador(sc, investigadorService);
                case 2 -> registrarExperimento(sc, investigadorService, experimentoService);
                case 3 -> listarExperimentos(experimentoService);
                case 4 -> verEstadisticasRapidas(experimentoService);
                case 5 -> exportarInvestigadoresCSV(sc, investigadorService);
                case 6 -> reporteService.generarReporteBasico();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private static void registrarInvestigador(Scanner sc, InvestigadorService investigadorService) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad;
        try {
            edad = Integer.parseInt(sc.nextLine());
            if (edad <= 0) {
                System.out.println("La edad debe ser positiva.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Edad inválida.");
            return;
        }

        Investigador inv = new Investigador(nombre, edad);
        investigadorService.agregarInvestigador(inv);
        System.out.println("Investigador registrado correctamente.");
    }

    private static void registrarExperimento(Scanner sc,
                                             InvestigadorService investigadorService,
                                             ExperimentoService experimentoService) {

        System.out.println("Tipo de experimento: 1) Químico  |  2) Físico");
        int tipo;
        try {
            tipo = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Opción inválida.");
            return;
        }

        System.out.print("Nombre del experimento: ");
        String nombre = sc.nextLine();

        System.out.print("Duración en minutos: ");
        int duracion;
        try {
            duracion = Integer.parseInt(sc.nextLine());
            if (duracion <= 0) {
                System.out.println("La duración debe ser positiva.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Duración inválida.");
            return;
        }

        System.out.print("¿Resultado exitoso? (true/false): ");
        boolean exito;
        try {
            exito = Boolean.parseBoolean(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Valor inválido.");
            return;
        }

        if (tipo == 1) {
            registrarExperimentoQuimico(sc, investigadorService, experimentoService,
                    nombre, duracion, exito);
        } else if (tipo == 2) {
            registrarExperimentoFisico(sc, investigadorService, experimentoService,
                    nombre, duracion, exito);
        } else {
            System.out.println("Tipo no válido.");
        }
    }

    private static void registrarExperimentoQuimico(Scanner sc,
                                                    InvestigadorService investigadorService,
                                                    ExperimentoService experimentoService,
                                                    String nombre,
                                                    int duracion,
                                                    boolean exito) {

        System.out.print("Tipo de reactivo: ");
        String reactivo = sc.nextLine();

        System.out.print("Nombre del investigador responsable: ");
        String invName = sc.nextLine();

        Investigador inv = investigadorService.buscarPorNombre(invName);
        if (inv == null) {
            System.out.println("No se encontró un investigador con ese nombre.");
            return;
        }

        inv.incrementarExperimentos();
        ExperimentoQuimico exp = new ExperimentoQuimico(nombre, duracion, exito, reactivo, inv);
        experimentoService.registrarExperimento(exp);

        System.out.println("Experimento químico registrado correctamente.");
    }

    private static void registrarExperimentoFisico(Scanner sc,
                                                   InvestigadorService investigadorService,
                                                   ExperimentoService experimentoService,
                                                   String nombre,
                                                   int duracion,
                                                   boolean exito) {

        System.out.print("Instrumento utilizado: ");
        String instrumento = sc.nextLine();

        List<Investigador> investigadores = new ArrayList<>();
        System.out.println("Ingrese nombres de investigadores (escriba FIN para terminar):");
        while (true) {
            String nom = sc.nextLine();
            if ("FIN".equalsIgnoreCase(nom)) break;

            Investigador i = investigadorService.buscarPorNombre(nom);
            if (i != null) {
                i.incrementarExperimentos();
                investigadores.add(i);
            } else {
                System.out.println("No se encontró ese investigador.");
            }
        }

        if (investigadores.isEmpty()) {
            System.out.println("Debe haber al menos un investigador asociado.");
            return;
        }

        ExperimentoFisico exp = new ExperimentoFisico(nombre, duracion, exito, instrumento, investigadores);
        experimentoService.registrarExperimento(exp);

        System.out.println("Experimento físico registrado correctamente.");
    }

    private static void listarExperimentos(ExperimentoService experimentoService) {
        if (experimentoService.listarExperimentos().isEmpty()) {
            System.out.println("No hay experimentos registrados.");
            return;
        }

        System.out.println("=== LISTA DE EXPERIMENTOS ===");
        experimentoService.listarExperimentos().forEach(System.out::println);
    }

    private static void verEstadisticasRapidas(ExperimentoService experimentoService) {
        System.out.println("Total experimentos: " + experimentoService.listarExperimentos().size());
        System.out.println("Éxitos: " + experimentoService.contarExitosos());
        System.out.println("Fallos: " + experimentoService.contarFallidos());
        System.out.println("Promedio de duración: " + experimentoService.promedioDuracion() + " min");
        System.out.println("Porcentaje de éxito: " + experimentoService.porcentajeExito() + " %");
        var masLargo = experimentoService.mayorDuracion();
        if (masLargo != null) {
            System.out.println("Experimento de mayor duración: " + masLargo);
        }
    }

    private static void exportarInvestigadoresCSV(Scanner sc,
                                                  InvestigadorService investigadorService) {
        System.out.print("Ruta del archivo CSV (ej: investigadores.csv): ");
        String path = sc.nextLine();
        if (path == null || path.isBlank()) {
            path = "investigadores.csv";
        }
        investigadorService.exportarCSV(path);
    }
}
