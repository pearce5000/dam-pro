package mision02;

/**
 * Programa de prueba de la misión 2.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio2 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 02: proyecto preparado");


        Espada espada1 = new Espada("Espada básica", "Madera", 10);
        Espada espada2 = new Espada("Espada guerrera", "Diamante", 25);
        Espada espada3 = new Espada("Espada legendaria", "Diamante", 50);

        espada1.mostrarInformacion();
        espada2.mostrarInformacion();
        espada3.mostrarInformacion();

        if (espada1.equals(espada2) || espada2.equals(espada3) || espada1.equals(espada3)) {
            System.out.println("Las espadas son iguales");
        } else {
            System.out.println("Las espadas son diferentes");
        }
    }
}
