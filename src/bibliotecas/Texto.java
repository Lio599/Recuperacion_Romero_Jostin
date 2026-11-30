/*
 * Universidad de las Fuerzas Armadas - ESPE
 * Asignatura: Fundamentos de Programacion B
 * Actividad: Recuperacion - Bibliotecas propias en Java
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 30/11/2026
 */

package bibliotecas;

public class Texto {

    // Convierte el texto a mayusculas.
    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }

    // Convierte el texto a minusculas.
    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }

    // Cuenta todos los caracteres del texto.
    public static int contarCaracteres(String texto) {
        return texto.length();
    }

    // Invierte el orden de los caracteres.
    public static String invertir(String texto) {
        return new StringBuilder(texto).reverse().toString();
    }
    /* 
    Cuenta las palabras separadas por espacios, el trim quita espacios de los extremos y 
    split separa las palabras.
    Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    */
    public static int contarPalabras(String texto) {
        texto = texto.trim();
        if (texto.isEmpty()) {
            return 0;
        }
        String[] palabras = texto.split("\\s+");
        return palabras.length;
    }
    /* 
    cambia un texto por otro dentro de una frase, se usa el metodo replace de String.
    Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
    */
    public static String reemplazar(String texto, String anterior, String nuevo) {
        return texto.replace(anterior, nuevo);
    }
}
