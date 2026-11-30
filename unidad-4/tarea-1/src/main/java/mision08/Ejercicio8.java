package mision08;

/**
 * Programa de prueba de la misión 8.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio8 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 08: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.

        Cofre cofre = new Cofre("Alpha", 50, false);
        System.out.println(cofre.abrir());
        System.out.println(cofre.abrir());
    }
}
