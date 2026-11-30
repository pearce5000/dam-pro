package mision07;

/**
 * Programa de prueba de la misión 7.
 * @author Alumno
 * @version 1.0
 */
public class Ejercicio7 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 07: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.

        Armadura armadura = new Armadura("Alpha", 80);
        System.out.println(armadura.recibirGolpe());
        System.out.println(armadura.recibirGolpe());
    }
}
