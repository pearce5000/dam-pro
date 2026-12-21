package ies.puerto.es.mision1;

/**
 * Mision1
 * @author Daniel Morales
 * @version 1.0.0
 */

// TODO: JavaDoc de la clase.
public class Mision1 {
    // TODO: JavaDoc y demostración con caso correcto y caso límite.
    public static void main(String[] args) {
        // TODO: Crear objetos, ejecutar operaciones y mostrar resultados.
        Motor motor = new Motor("M-01", 80, 50);
        Kart lightning = new Kart("K-01", "Lightning", motor);
        System.out.println(motor);
        System.out.println(lightning);
        lightning.acelerar(20);
        System.out.println(lightning);
        lightning.acelerar(40);
        System.out.println(lightning);
        lightning.frenar(100);
        System.out.println(lightning);
    }
}
