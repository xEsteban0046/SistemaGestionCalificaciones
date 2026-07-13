package com.mycompany.sistemagestioncalificaciones;

import java.util.Arrays;
import java.util.Scanner;

public class SistemaGestionCalificaciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] calificacionesOriginales = new double[10];

        System.out.println("=== Sistema de Gestión de Calificaciones ===");
        
        // 1. Ingresar 10 calificaciones
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese la calificación " + (i + 1) + ": ");
            calificacionesOriginales[i] = scanner.nextDouble();
        }

        // 2. Mostrar las calificaciones originales
        System.out.println("\nCalificaciones originales: " + Arrays.toString(calificacionesOriginales));

        // Clones del arreglo para aplicar cada algoritmo de forma independiente
        double[] arregloBurbuja = calificacionesOriginales.clone();
        double[] arregloSeleccion = calificacionesOriginales.clone();
        double[] arregloInsercion = calificacionesOriginales.clone();

        // 3. Ordenar las calificaciones mediante Selección, Inserción y Burbuja
        int intercambiosBurbuja = ordenamientoBurbuja(arregloBurbuja);
        int intercambiosSeleccion = ordenamientoSeleccion(arregloSeleccion);
        int intercambiosInsercion = ordenamientoInsercion(arregloInsercion);

        // 4. Comparar los resultados obtenidos por cada algoritmo
        System.out.println("\n--- Resultados del Ordenamiento ---");
        System.out.println("Arreglo ordenado por Burbuja:   " + Arrays.toString(arregloBurbuja) + " | Intercambios: " + intercambiosBurbuja);
        System.out.println("Arreglo ordenado por Selección: " + Arrays.toString(arregloSeleccion) + " | Intercambios: " + intercambiosSeleccion);
        System.out.println("Arreglo ordenado por Inserción: " + Arrays.toString(arregloInsercion) + " | Intercambios: " + intercambiosInsercion);

        // 5. Solicitar una calificación al usuario para buscar
        System.out.print("\nIngrese la calificación que desea buscar: ");
        double notaBuscar = scanner.nextDouble();

        // Búsqueda Secuencial (se puede hacer sobre cualquier arreglo, usaremos el original)
        int posSecuencial = busquedaSecuencial(calificacionesOriginales, notaBuscar);
        
        // Búsqueda Binaria (requiere estrictamente el arreglo ordenado)
        int posBinaria = busquedaBinaria(arregloBurbuja, notaBuscar);

        // 6. Mostrar la posición donde se encontró o indicar que no existe
        System.out.println("\n--- Resultados de la Búsqueda ---");
        System.out.print("Búsqueda Secuencial (en arreglo original): ");
        if (posSecuencial != -1) {
            System.out.println("Encontrado en la posición (índice): " + posSecuencial);
        } else {
            System.out.println("La calificación no existe.");
        }

        System.out.print("Búsqueda Binaria (en arreglo ordenado): ");
        if (posBinaria != -1) {
            System.out.println("Encontrado en la posición (índice): " + posBinaria);
        } else {
            System.out.println("La calificación no existe.");
        }

        scanner.close();
    }

    // --- ALGORITMOS DE ORDENAMIENTO ---

    public static int ordenamientoBurbuja(double[] arr) {
        int intercambios = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    intercambios++;
                }
            }
        }
        return intercambios;
    }

    public static int ordenamientoSeleccion(double[] arr) {
        int intercambios = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }
            if (indiceMinimo != i) {
                double temp = arr[i];
                arr[i] = arr[indiceMinimo];
                arr[indiceMinimo] = temp;
                intercambios++;
            }
        }
        return intercambios;
    }

    public static int ordenamientoInsercion(double[] arr) {
        int intercambios = 0;
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            double valorActual = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > valorActual) {
                arr[j + 1] = arr[j]; // Desplazamiento
                j--;
                intercambios++; // Se cuenta el desplazamiento/intercambio de posición
            }
            arr[j + 1] = valorActual;
        }
        return intercambios;
    }

    // --- ALGORITMOS DE BÚSQUEDA ---

    public static int busquedaSecuencial(double[] arr, double objetivo) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == objetivo) {
                return i; // Retorna el índice
            }
        }
        return -1; // No encontrado
    }

    public static int busquedaBinaria(double[] arr, double objetivo) {
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (arr[medio] == objetivo) {
                return medio; // Retorna el índice
            }
            if (arr[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1; // No encontrado
    }
}