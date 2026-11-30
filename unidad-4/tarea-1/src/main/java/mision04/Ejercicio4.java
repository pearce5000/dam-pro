package mision04;

/**
 * Programa de prueba de la misión 4.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 04: proyecto preparado");
        // TODO: Crea los objetos con nombres descriptivos.
        // TODO: Ejecuta las pruebas indicadas en el README.
        // Elimina el mensaje inicial cuando hayas completado las pruebas.
        Monedero monedero = new Monedero("Shadow");
        System.out.println("Inicial: "+ monedero.getMonedas());
        monedero.ganarMonedas(50);
        System.out.println("Tras ganar: "+ monedero.getMonedas());
        monedero.gastarMonedas(80);
        System.out.println("Tras comprar: "+monedero.getMonedas());
        monedero.gastarMonedas(200);
        monedero.ganarMonedas(-50);
        System.out.println("Final: "+monedero.getMonedas());
    }
}
