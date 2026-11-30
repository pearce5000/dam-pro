package mision09;

/**
 * Programa de prueba de la misión 9.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio9 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 09: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.

        Montura montura = new Montura("Alpha", 60);
        System.out.println(montura.viajar());
        System.out.println(montura.viajar());
        System.out.println(montura.viajar());
    }
}
