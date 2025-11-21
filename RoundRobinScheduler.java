package com.mycompany.roundrobinscheduler;

import java.util.Scanner;

public class RoundRobinScheduler {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de procesos: ");
        int n = Math.max(1, scanner.nextInt());

        String[] nombres = new String[n];
        int[] tiemposEjecucion = new int[n];
        int[] tiemposLlegada = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el nombre del proceso " + (i + 1) + ": ");
            nombres[i] = scanner.next();

            System.out.print("Ingrese el tiempo de ejecución del proceso " + (i + 1) + ": ");
            tiemposEjecucion[i] = Math.max(0, scanner.nextInt());

            System.out.print("Ingrese el tiempo de llegada del proceso " + (i + 1) + ": ");
            tiemposLlegada[i] = Math.max(0, scanner.nextInt());
        }

        int sumTiemposEjecucion = 0;
        for (int tiempo : tiemposEjecucion) {
            sumTiemposEjecucion += tiempo;
        }

        int quantum = (n > 0) ? Math.max(1, sumTiemposEjecucion / n) : 0;

        System.out.println("El valor del quantum es: " + quantum);

        int[] tiemposFinales = new int[n];
        int tiempoActual = 0;
        int procesoIndex = 0;

        while (tiempoActual < sumTiemposEjecucion) {
            boolean procesoEjecutado = false;

            for (int i = 0; i < n; i++) {
                int actualIndex = (procesoIndex + i) % n;
                if (tiemposLlegada[actualIndex] <= tiempoActual && tiemposEjecucion[actualIndex] > 0) {
                    int tiempoEjecucionActual = Math.min(quantum, tiemposEjecucion[actualIndex]);
                    tiempoActual += tiempoEjecucionActual;
                    tiemposEjecucion[actualIndex] -= tiempoEjecucionActual;
                    tiemposFinales[actualIndex] = tiempoActual;
                    procesoEjecutado = true;
                    break;
                }
            }

            if (!procesoEjecutado) {
                tiempoActual++;
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Tiempo final de " + nombres[i] + ": " + tiemposFinales[i]);
        }
    }
}