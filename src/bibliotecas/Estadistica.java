/*
 * Universidad de las Fuerzas Armadas - ESPE
 * Asignatura: Fundamentos de Programacion B
 * Actividad: Recuperacion - Bibliotecas propias en Java
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 30/11/2026
 */

package bibliotecas;

import java.util.Arrays;
import java.util.Random;

public class Estadistica {

    // Genera notas aleatorias entre 0 y 20.
    public static int[] generarNotas(int cantidad) {
        Random azar = new Random();
        int[] notas = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            notas[i] = azar.nextInt(21);
        }
        return notas;
    }

    // Calcula el promedio de un arreglo.
    public static double promedio(int[] notas) {
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        return (double) suma / notas.length;
    }

    // Devuelve la nota mayor.
    public static int maximo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[ordenadas.length - 1];
    }

    // Devuelve la nota menor.
    public static int minimo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[0];
    }

    // Cuenta las notas mayores o iguales a 14.
    public static int aprobados(int[] notas) {
        int contador = 0;
        for (int nota : notas) {
            if (nota >= 14) {
                contador++;
            }
        }
        return contador;
    }

    // Devuelve una copia ordenada del arreglo.
    public static int[] ordenar(int[] notas) {
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        return copia;
    }
    /*
    Calcula la mediana de las notas.
    Se usa Arrays.sort para ordenar una copia sin modificar el original.
    fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
    */
    public static double mediana(int[] notas) {
        int[] copia = ordenar(notas);
        int medio = copia.length / 2;
        if (copia.length % 2 == 1) {
            return copia[medio];
        }
        return (copia[medio - 1] + copia[medio]) / 2.0;
    }

    /*
    Comprueba si existe una nota en el arreglo.
    binarySearch busca en el arreglo ordenado.
    Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
    */
    public static boolean existeNota(int[] notas, int nota) {
        int[] copia = ordenar(notas);
        return Arrays.binarySearch(copia, nota) >= 0;
    }
}
