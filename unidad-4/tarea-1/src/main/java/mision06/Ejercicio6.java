package mision06;

/**
 * Programa de prueba de la misión 6.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio6 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 06: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.


        Pocion pocion = new Pocion("Alpha", 3);

        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
    }
}
