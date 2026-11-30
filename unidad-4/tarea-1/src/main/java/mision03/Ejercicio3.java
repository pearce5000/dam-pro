package mision03;

/**
 * Programa de prueba de la misión 3.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio3 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 03: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.

        Jugador jugador1 = new Jugador("Shadow", 100);
        jugador1.mostrarVida();
        jugador1.recibirDanio(30);
        jugador1.mostrarVida();
        jugador1.recibirDanio(20);
        jugador1.mostrarVida();
        jugador1.curar(25);
        jugador1.mostrarVida();
    }
}
