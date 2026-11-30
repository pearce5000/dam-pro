package mision10;

/**
 * Programa de prueba de la misión 10.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio10 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 10: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.

        Mision mision = new Mision("Alpha", 100);
        System.out.println(mision.completar());
        System.out.println(mision.completar());
    }
}
