/*
 * Universidad de las Fuerzas Armadas - ESPE
 * Asignatura: Fundamentos de Programacion B
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 30/11/2026
 */

import java.util.Scanner;
import java.util.Locale;
import java.util.Arrays;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import bibliotecas.Matematicas;
import bibliotecas.Texto;
import bibliotecas.Estadistica;
import bibliotecas.Fechas;

public class App {

    // Muestra las opciones del menu.
    public static void mostrarMenu() {
        System.out.println("\n------ Seleccione una Biblioteca ------");
        System.out.println("1. Matematicas");
        System.out.println("2. Texto");
        System.out.println("3. Estadistica");
        System.out.println("4. Fechas");
        System.out.println("0. Salir");
    }
    // Lee un entero dentro de un rango.
    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);

            if (sc.hasNextInt()) {
                int numero = sc.nextInt();
                sc.nextLine();

                if (numero >= min && numero <= max) {
                    return numero;
                }
            } else {
                sc.nextLine();
            }

            System.out.println("Ingrese un entero entre " + min + " y " + max + ".");
        }
    }
    // Lee un numero decimal valido.
    public static double leerDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);

            if (sc.hasNextDouble()) {
                double numero = sc.nextDouble();
                sc.nextLine();

                if (Double.isFinite(numero)) {
                    return numero;
                }
            } else {
                sc.nextLine();
            }

            System.out.println("Ingrese un numero valido. Use punto para decimales.");
        }
    }
    // Lee un texto que no este vacio.
    public static String leerTexto(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine();

            if (!texto.trim().isEmpty()) {
                return texto;
            }

            System.out.println("El texto no puede estar vacio.");
        }
    }
    // Lee una fecha con el formato indicado.
    public static LocalDate leerFecha(Scanner sc) {
        while (true) {
            System.out.print("Fecha (AAAA-MM-DD): ");

            try {
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException error) {
                System.out.println("Fecha incorrecto intentelo nuevamente, recuerde que es Año-Mes-Dia");
            }
        }
    }
    // pide y ejecuta dos metodos nuevos de Matematicas.
    public static void probarMatematicas(Scanner sc) {
        double a = leerDecimal(sc, "1° numero: ");
        double b = leerDecimal(sc, "2° numero: ");

        System.out.printf("Mayor: %.2f%n", Matematicas.mayor(a, b));
        System.out.printf("Valor absoluto del primero: %.2f%n", Matematicas.valorAbsoluto(a));
    }
    //el metodo recibe una frase y prueba contarPalabras y reemplazar.
    public static void probarTexto(Scanner sc) {
        String frase = leerTexto(sc, "Escriba una frase: ");
        String buscar = leerTexto(sc, "Texto que desea cambiar: ");

        System.out.print("Nuevo texto: ");
        String nuevo = sc.nextLine();

        System.out.println("Cantidad de palabras: " + Texto.contarPalabras(frase));
        System.out.println("Frase modificada: " + Texto.reemplazar(frase, buscar, nuevo));
    }
    // lee las notas, calcula la mediana y busca una nota.
    public static void probarEstadistica(Scanner sc) {
        int cantidad = leerEntero(sc, "Cantidad de notas (1 a 10): ", 1, 10);
        int[] notas = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            notas[i] = leerEntero(sc, "Nota " + (i + 1) + " (0 a 20): ", 0, 20);
        }

        int buscada = leerEntero(sc, "Nota que desea buscar (0 a 20): ", 0, 20);

        System.out.println("Notas: " + Arrays.toString(notas));
        System.out.printf("Mediana: %.2f%n", Estadistica.mediana(notas));
        System.out.println("Existe la nota " + buscada + "? " + Estadistica.existeNota(notas, buscada));
    }
    // comprueba el ano bisiesto con el metodo y suma meses a una fecha.
    public static void probarFechas(Scanner sc) {
        int anio = leerEntero(sc, "Año a revisar (1 a 9999): ", 1, 9999);
        LocalDate fecha = leerFecha(sc);
        int meses = leerEntero(sc, "Meses a sumar (0 a 12): ", 0, 12);

        System.out.println("Es bisiesto? " + Fechas.esBisiesto(anio));
        System.out.println("Fecha nueva: " + Fechas.sumarMeses(fecha, meses));
    }

    //se hace un main con los apartados:
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Elija una opcion: ", 0, 4);

            switch (opcion) {
                case 1:
                    probarMatematicas(sc);
                    break;
                case 2:
                    probarTexto(sc);
                    break;
                case 3:
                    probarEstadistica(sc);
                    break;
                case 4:
                    probarFechas(sc);
                    break;
                case 0:
                    System.out.println("Programa terminado.");
                    break;
            }
        } while (opcion != 0);
        sc.close();
    }
}