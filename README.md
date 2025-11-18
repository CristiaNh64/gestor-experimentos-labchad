# Gestor de Experimentos - Laboratorio Chad

Trabajo Práctico Final JAVA - Informatorio Chaco 2025.

## Descripción

Aplicación de consola que permite gestionar los experimentos realizados en el **Laboratorio Chad**, registrando
investigadores, experimentos físicos y químicos, y generando estadísticas y reportes simples.

## Funcionalidades

- Registrar investigadores.
- Registrar experimentos:
  - **Químicos**: un solo investigador, tipo de reactivo.
  - **Físicos**: uno o varios investigadores, instrumento utilizado.
- Listar experimentos realizados con su tipo y resultado.
- Mostrar el total de experimentos exitosos y fallidos.
- Calcular y mostrar el experimento de mayor duración.
- Generar reporte por consola con:
  - Promedio de duración de los experimentos.
  - Porcentaje de éxito global.
  - Investigador que realizó más experimentos.
- Exportar a archivo `.csv` todos los investigadores con:
  - `nombre, edad, cantidad_experimentos`.

## Requisitos técnicos cubiertos

- Proyecto con estructura **Maven**.
- Aplicación de **POO**:
  - Encapsulamiento.
  - Herencia (clase abstracta `Experimento` y subclases `ExperimentoQuimico` y `ExperimentoFisico`).
  - Polimorfismo (uso de referencias `Experimento`).
  - Composición (relación entre `Experimento` e `Investigador`).
- Interfaces y servicios:
  - `InvestigadorService`, `ExperimentoService`, `ReporteService` y sus implementaciones.
- Separación por paquetes:
  - `modelo`, `servicios`, `app`.
- Menú interactivo por consola con bucle `do-while`.
- Validaciones básicas de entrada de datos.

## Cómo ejecutar

1. Importar el proyecto como **Maven** en tu IDE (IntelliJ, Eclipse, NetBeans, etc.), o desde consola:

```bash
mvn clean package
```

2. Ejecutar la clase `Main` desde tu IDE  
   o desde consola con:

```bash
mvn exec:java -Dexec.mainClass="com.labchad.app.Main"
```

## Exportar CSV

Cuando seleccionás la opción de exportar a CSV, la aplicación te pide una ruta.
Si la dejás vacía, se creará un archivo `investigadores.csv` en el directorio donde ejecutes el programa.

## Diagrama de clases

El diagrama de clases está definido en `docs/diagrama_clases.puml` en formato **PlantUML**.
Podés abrirlo con cualquier herramienta compatible (PlantUML, IntelliJ con plugin, etc.).
