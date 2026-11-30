package mision09;

/**
 * Representa una montura del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Montura {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().

    private final String nombre = "Alpha";
    private int energia;

    public Montura() {}


    public Montura(String nombre, int energia) {
        this.energia = energia;
    }

    public boolean viajar() {
        if (energia < 30) {
            return false;
        }
        energia -= 30;
        return true;
    }
}
