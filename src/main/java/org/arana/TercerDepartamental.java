package org.arana;

import java.util.Scanner;

public class TercerDepartamental {

    public static Scanner scanner = new Scanner(System.in);

    public static int numAlumnos = 0;
    public static int numMaterias = 0;

    public static String[] alumnos;
    public static String[] materias;
    public static double[][] calificaciones;
    public static double[] promedios;

    public static void main(String[] args) {
        mostrarEncabezadoProyecto();

        configuracionInicial();

        menuPrincipal();
    }

    private static void mostrarEncabezadoProyecto() {
        System.out.println("==========================================");
        System.out.println("       TERCER EXAMEN DEPARTAMENTAL        ");
        System.out.println("==========================================");
        System.out.println("Alumno: Leonardo Arana Millan");
        System.out.println("Boleta: 2026090087");
        System.out.println("Grupo: 31M10");
        System.out.println("Proyecto: Sistema de control de calificaciones escolares");
        System.out.println("==========================================");
    }

    public static void configuracionInicial() {
        System.out.println("==========================================");
        System.out.println("        CONFIGURACIÓN DEL SISTEMA         ");
        System.out.println("==========================================");

        do {
            System.out.print("Número de alumnos: ");
            numAlumnos = scanner.nextInt();
        } while (numAlumnos <= 0);

        do {
            System.out.print("Número de materias: ");
            numMaterias = scanner.nextInt();
        } while (numMaterias <= 0);

        scanner.nextLine();

        alumnos = new String[numAlumnos];
        materias = new String[numMaterias];
        calificaciones = new double[numAlumnos][numMaterias];
        promedios = new double[numAlumnos];

        for (int i = 0; i < numMaterias; i++) {
            System.out.print("Nombre de la materia " + (i + 1) + ": ");
            materias[i] = scanner.nextLine().trim();
        }

        System.out.println("\nConfiguración realizada correctamente.");
        System.out.println("==========================================\n");
    }
    public static void menuPrincipal() {
        int opcion = 0;
        int opcionSalir = numMaterias + 5;

        do {
            System.out.println("==========================================");
            System.out.println("         SISTEMA DE CALIFICACIONES        ");
            System.out.println("==========================================");
            System.out.println("1. Capturar alumnos");

            for (int i = 0; i < numMaterias; i++) {
                System.out.println((i + 2) + ". Capturar calificaciones de " + materias[i]);
            }

            System.out.println((numMaterias + 2) + ". Mostrar calificaciones");
            System.out.println((numMaterias + 3) + ". Mostrar promedios por alumno");
            System.out.println((numMaterias + 4) + ". Ordenar alumnos por promedio");
            System.out.println(opcionSalir + ". Salir");
            System.out.println("==========================================");
            System.out.print("Selecciona una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
                System.out.println();

                if (opcion == 1) {
                    capturarAlumnos();
                } else if (opcion >= 2 && opcion <= numMaterias + 1) {
                    int indiceMateria = opcion - 2;
                    capturarCalificacionesMateria(indiceMateria);
                } else if (opcion == numMaterias + 2) {
                    mostrarCalificaciones();
                } else if (opcion == numMaterias + 3) {
                    mostrarPromedios();
                } else if (opcion == numMaterias + 4) {
                    ordenarAlumnosPorBurbuja();
                } else if (opcion == opcionSalir) {
                    System.out.println("Saliendo del programa...");
                } else {
                    System.out.println("Opción no válida. Intenta de nuevo.\n");
                }
            } else {
                System.out.println("Entrada inválida. Ingresa un número.\n");
                scanner.next();
            }

        } while (opcion != opcionSalir);
    }

    public static void capturarAlumnos() {
        System.out.println("==========================================");
        System.out.println("           CAPTURA DE ALUMNOS             ");
        System.out.println("==========================================");

        for (int i = 0; i < numAlumnos; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            alumnos[i] = scanner.nextLine().trim();
        }

        System.out.println("\nAlumnos registrados correctamente.\n");
    }

    public static void capturarCalificacionesMateria(int indiceMateria) {
        System.out.println("==========================================");
        System.out.println("      CAPTURA DE CALIFICACIONES           ");
        System.out.println("              " + materias[indiceMateria].toUpperCase());
        System.out.println("==========================================");

        for (int i = 0; i < numAlumnos; i++) {
            String nombreAlumno = (alumnos[i] != null && !alumnos[i].isEmpty()) ? alumnos[i] : "Alumno " + (i + 1);
            System.out.print("Calificación de " + nombreAlumno + ": ");
            calificaciones[i][indiceMateria] = scanner.nextDouble();
        }
        scanner.nextLine(); // Limpiar el búfer

        System.out.println("\nCalificaciones registradas correctamente.\n");
    }

    public static void mostrarCalificaciones() {
        System.out.println("==========================================");
        System.out.println("              CALIFICACIONES              ");
        System.out.println("==========================================");

        System.out.printf("%-12s", "Alumno");
        for (String materia : materias) {
            System.out.printf("%-15s", materia);
        }
        System.out.println();
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < numAlumnos; i++) {
            String nombreAlumno = (alumnos[i] != null) ? alumnos[i] : "Alumno " + (i + 1);
            System.out.printf("%-12s", nombreAlumno);
            for (int j = 0; j < numMaterias; j++) {
                System.out.printf("%-15.0f", calificaciones[i][j]);
            }
            System.out.println();
        }
        System.out.println("==========================================\n");
    }

    public static void calcularYMostrarPromedios() {
        System.out.println("==========================================");
        System.out.println("           PROMEDIOS POR ALUMNO           ");
        System.out.println("==========================================");

        System.out.printf("%-12s %-10s\n", "Alumno", "Promedio");
        System.out.println("------------------------------------------");

        for (int i = 0; i < numAlumnos; i++) {
            double suma = 0;
            for (int j = 0; j < numMaterias; j++) {
                suma += calificaciones[i][j];
            }
            promedios[i] = suma / numMaterias;

            String nombreAlumno = (alumnos[i] != null) ? alumnos[i] : "Alumno " + (i + 1);
            System.out.printf("%-12s %-10.2f", nombreAlumno, promedios[i]);
        }
        System.out.println("==========================================");
    }

    public static void mostrarPromedios() {
        calcularYMostrarPromedios();
    }

    public static void ordenarAlumnosPorBurbuja() {
        for (int i = 0; i < numAlumnos; i++) {
            double suma = 0;
            for (int j = 0; j < numMaterias; j++) {
                suma += calificaciones[i][j];
            }
            promedios[i] = suma / numMaterias;
        }

        for (int i = 0; i < numAlumnos - 1; i++) {
            for (int j = 0; j < numAlumnos - 1 - i; j++) {
                if (promedios[j] < promedios[j + 1]) {
                    double tempProm = promedios[j];
                    promedios[j] = promedios[j + 1];
                    promedios[j + 1] = tempProm;

                    String tempAlumno = alumnos[j];
                    alumnos[j] = alumnos[j + 1];
                    alumnos[j + 1] = tempAlumno;

                    for (int k = 0; k < numMaterias; k++) {
                        double tempCalif = calificaciones[j][k];
                        calificaciones[j][k] = calificaciones[j + 1][k];
                        calificaciones[j + 1][k] = tempCalif;
                    }
                }
            }
        }

        System.out.println("==========================================");
        System.out.println("       ALUMNOS ORDENADOS POR PROMEDIO     ");
        System.out.println("==========================================");

        System.out.printf("%-12s", "Alumno");
        for (String materia : materias) {
            System.out.printf("%-15s", materia);
        }
        System.out.printf("%-10s", "Promedio");
        System.out.println("------------------------------------------------------------------");

        for (int i = 0; i < numAlumnos; i++) {
            String nombreAlumno = (alumnos[i] != null) ? alumnos[i] : "Alumno " + (i + 1);
            System.out.printf("%-12s", nombreAlumno);
            for (int j = 0; j < numMaterias; j++) {
                System.out.printf("%-15.0f", calificaciones[i][j]);
            }
            System.out.printf("%-10.2f", promedios[i]);
        }
        System.out.println("==========================================");
    }
}