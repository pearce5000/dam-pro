package juego.mision08;

/**
 *
 */
public class CofreJefe {
    // TODO: Declara los atributos indicados en el enunciado.

    public CofreJefe(String runa, int recompensa) {
        if (runa == null || runa.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (recompensa < 1) {
            throw new IllegalArgumentException();
        }
        throw new UnsupportedOperationException("Misión pendiente");
    }

    public int abrir() {
        throw new UnsupportedOperationException("Misión pendiente");
    }

    // TODO: Sobrescribe toString(), equals(Object) y hashCode().

}
