/*
 * Universidad de las Fuerzas Armadas - ESPE
 * Asignatura: Fundamentos de Programacion B
 * Actividad: Recuperacion - Bibliotecas propias en Java
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 30/11/2026
 */

package bibliotecas;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Fechas {

    // Calcula la edad en anos.
    public static int calcularEdad(LocalDate nacimiento) {
        return Period.between(nacimiento, LocalDate.now()).getYears();
    }

    // Cuenta los dias desde una fecha hasta hoy.
    public static long diasVividos(LocalDate nacimiento) {
        return ChronoUnit.DAYS.between(nacimiento, LocalDate.now());
    }

    // Devuelve el nombre del dia de la semana.
    public static String diaSemana(LocalDate fecha) {
        String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves",
                         "Viernes", "Sabado", "Domingo"};
        DayOfWeek dia = fecha.getDayOfWeek();
        return dias[dia.getValue() - 1];
    }

    // Presenta una fecha como dia/mes/ano.
    public static String formatear(LocalDate fecha) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato);
    }

    // Suma dias a la fecha recibida.
    public static LocalDate sumarDias(LocalDate fecha, int dias) {
        return fecha.plusDays(dias);
    }
    /* 
    ahora comprueba si el año tiene un dia extra en febrero.
    se usa isLeapYear de LocalDate.
    fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
    */
    public static boolean esBisiesto(int anio) {
        return LocalDate.of(anio, 1, 1).isLeapYear();
    }

    /* 
    devuelve la fecha despues de sumar cierta cantidad de meses, se usa plusMonths de LocalDate.
    fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
    */
    public static LocalDate sumarMeses(LocalDate fecha, int meses) {
        return fecha.plusMonths(meses);
    }
}
