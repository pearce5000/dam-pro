package mision05;

/**
 * Programa de prueba de la misión 5.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio5 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 05: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.

        PerfilJugador perfilJugador = new PerfilJugador("Shadow");
        perfilJugador.mostrarPerfil();
        perfilJugador.subirNivel();
        perfilJugador.ganarExperiencia(40);
        perfilJugador.ganarExperiencia(60);
        perfilJugador.subirNivel();
        perfilJugador.ganarExperiencia(-10);
        perfilJugador.mostrarPerfil();
    }
}
