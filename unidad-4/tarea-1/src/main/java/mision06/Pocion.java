package mision06;

/**
 * Representa una poción del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Pocion {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().
    private final String nombre = "Alpha";
    private int dosis;

    /**
     * Constructor por defecto
     */
    public Pocion () {}

    /**
     * Constructor de la clase
     * @param nombre String nombre de la pocion
     * @param dosis int cantidad de dosis disponible de la pocion
     */
    public Pocion(String nombre, int dosis) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.dosis = dosis;
    }

    public int beber() {
        if (dosis == 0) {
            return 0;
        }
        dosis--;
        return 25;
    }
}
