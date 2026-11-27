package mision01;

/**
 * Programa de prueba de la misión 1.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio1 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        System.out.println("Misión 01: proyecto preparado");
        Personaje personaje1 = new Personaje("Shadow", 1, 100);
        Personaje personaje2 = new Personaje("Ghost", 3, 80);

        System.out.println(personaje1);
        System.out.println(personaje2);

        if (personaje1.equals(personaje2)) {
            System.out.println("Son el mismo personaje");
        } else {
            System.out.println("Son personajes diferentes");
        }
    }
}
