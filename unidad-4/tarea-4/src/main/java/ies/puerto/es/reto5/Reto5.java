package ies.puerto.es.reto5;

/**
 * Clase main del Reto5
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Reto5 {
    // TODO: JavaDoc y demostración con caso correcto y caso límite.
    public static void main(String[] args) {
        Jugador jugador = new Jugador();
        System.out.println(jugador.comprar(new Producto()));
        System.out.println(jugador.getMonedero().getSaldo());
    }
}
