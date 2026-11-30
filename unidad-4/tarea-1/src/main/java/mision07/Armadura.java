package mision07;

/**
 * Representa una armadura del videojuego.
 * @author Alumno
 * @version 1.0
 */
public class Armadura {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().

    private final String nombre = "Alpha";
    private int resistencia;

    public Armadura() {}

    public Armadura(String nombre, int resistencia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede esstar vacio");
        }
        if (resistencia > 100 || resistencia < 0) {
            throw new IllegalArgumentException("Resistencia invalida");
        }
        this.resistencia = resistencia;
    }

    public int recibirGolpe() {
        resistencia = Math.max(0, resistencia - 20);
        return resistencia;
    }






}
