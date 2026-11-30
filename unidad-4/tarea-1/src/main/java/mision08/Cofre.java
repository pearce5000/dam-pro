package mision08;

/**
 * Representa un cofre del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Cofre {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().

    private final String nombre = "Alpha";
    private int monedas;
    private boolean abierto = false;

    public Cofre() {}

    public Cofre(String nombre, int monedas, boolean abierto) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (monedas < 0) {
            throw new IllegalArgumentException("Las monedas deben ser positivas");
        }
        this.monedas = monedas;
        this.abierto = abierto;
    }

    public int abrir() {
        if (abierto) {
            return 0;
        }
        abierto = true;
        return monedas;
    }
}
