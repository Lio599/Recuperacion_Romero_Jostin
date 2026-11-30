/*
 * Universidad de las Fuerzas Armadas - ESPE
 * Asignatura: Fundamentos de Programacion B
 * Actividad: Recuperacion - Bibliotecas propias en Java
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 30/11/2026
 */

package bibliotecas;

public class Matematicas {

    // Suma dos numeros.
    public static double sumar(double a, double b) {
        return a + b;
    }

    // Resta dos numeros.
    public static double restar(double a, double b) {
        return a - b;
    }

    // Multiplica dos numeros.
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    // Divide dos numeros. Si el divisor es cero, devuelve cero.
    public static double dividir(double a, double b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    // Eleva la base a una potencia.
    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    // Obtiene la raiz cuadrada.
    public static double raiz(double numero) {
        return Math.sqrt(numero);
    }

    /* 
    Devuelve el mayor de dos numeros, se usa Math.max de la biblioteca estandar.
    Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    */
    public static double mayor(double a, double b) {
        return Math.max(a, b);
    }
    /* 
    Devuelve un numero sin signo negativo. Usa Math.abs de la biblioteca estandar.
    Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
    */
    public static double valorAbsoluto(double n) {
        return Math.abs(n);
    }
}
