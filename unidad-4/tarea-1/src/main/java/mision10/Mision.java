package mision10;

/**
 * Representa una misión del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Mision {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().

    private final String nombre = "Alpha";
    private int recompensa;
    private boolean completada;

    public Mision() {}

    public Mision(String nombre, int recompensa) {
        this.recompensa = recompensa;
    }

    public int completar() {
        if (completada) {
            return 0;
        }
        completada = true;
        return recompensa;
    }
}
