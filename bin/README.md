# Tarea de recuperación - Bibliotecas propias en Java

**Universidad:** Universidad de las Fuerzas Armadas - ESPE  
**Asignatura:** Fundamentos de Programación B  
**Estudiante:** Jostin Romero  
**NRC:** 37712  
**Docente:** Ing. Esteban Gonzabay Jimenez Mgtr.  
**Fecha del proyecto:** 30/11/2026  
**Entorno:** Visual Studio Code con extensión Java


### 1. ¿Qué es un paquete en Java y por qué agrupar clases?

Un paquete es una forma de reunir clases que tienen una relación entre sí.  
Sirve para tener los archivos ordenados y encontrarlos con mayor facilidad.  
También evita confundir clases que tengan el mismo nombre en proyectos diferentes.  
Además, ayuda a decidir qué clases se pueden utilizar desde otras partes del programa.  
**Fuente:** https://dev.java/learn/packages/

### 2. ¿Cuál es la diferencia entre una biblioteca estándar y un paquete propio?

La biblioteca estándar ya viene con Java y contiene clases preparadas para distintas tareas.  
Por ejemplo, `Math.pow` calcula potencias y se utiliza en el código base de `Matematicas`.  
Un paquete propio lo organizamos nosotros para reunir métodos que necesitamos en el proyecto.  
Aquí el paquete propio es `bibliotecas`, donde guardamos clases como `Texto` y `Fechas`.  
**Fuente:** https://dev.java/learn/packages/

### 3. ¿Por qué Math y String no requieren import, pero Arrays, Random y LocalDate sí?

`Math` y `String` pertenecen a `java.lang`, un paquete que Java reconoce automáticamente.  
En cambio, `Arrays` y `Random` están en el paquete `java.util`.  
La clase `LocalDate` pertenece a `java.time`, que sirve para trabajar con fechas.  
Por eso normalmente escribimos sus `import` al inicio, aunque también se pueden usar con su nombre completo.  
**Fuente:** https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/package-summary.html

### 4. ¿Qué significa public static y por qué llamamos Matematicas.sumar(2, 3)?

`public` permite que el método sea utilizado desde otras clases, como `App`.  
`static` indica que el método pertenece a la clase y no necesita un objeto creado por nosotros.  
Por eso escribimos el nombre de la clase seguido del nombre del método y sus argumentos.  
En `Matematicas.sumar(2, 3)`, los valores 2 y 3 se envían a los parámetros del método.  
**Fuente:** https://dev.java/learn/classes-objects/more-on-classes/



| Biblioteca | Método nuevo | ¿Qué hace? | Método estándar utilizado |
|---|---|---|---|
| Matemáticas | `mayor(double a, double b)` | Devuelve el mayor de dos números. | `Math.max` |
| Matemáticas | `valorAbsoluto(double n)` | Quita el signo negativo de un número. | `Math.abs` |
| Texto | `contarPalabras(String texto)` | Cuenta palabras de una frase. | `String.trim`, `String.split` |
| Texto | `reemplazar(String texto, String anterior, String nuevo)` | Reemplaza una palabra o fragmento. | `String.replace` |
| Estadística | `mediana(int[] notas)` | Obtiene el valor central de las notas. | `Arrays.sort` |
| Estadística | `existeNota(int[] notas, int nota)` | Busca una nota y devuelve true o false. | `Arrays.binarySearch` |
| Fechas | `esBisiesto(int anio)` | Comprueba si un año es bisiesto. | `LocalDate.isLeapYear` |
| Fechas | `sumarMeses(LocalDate fecha, int meses)` | Suma meses a una fecha. | `LocalDate.plusMonths` |

**Fuentes de los métodos:**

- [Java Math (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)
- [Java String (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
- [Java Arrays (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html)
- [Java LocalDate (JDK 21)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html)