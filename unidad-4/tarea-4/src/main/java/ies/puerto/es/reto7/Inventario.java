package ies.puerto.es.reto7;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Inventario {
    private final String identificador;
    private Objeto[] elementos;

    /**
     * Constructor por defecto
     */
    public Inventario() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Objeto[3];
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del inventario
     */
    public Inventario(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Objeto[3];
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del inventario
     * @param elementos Array de Objeto que están en el inventario
     */
    public Inventario(String identificador, Objeto[] elementos) {
        this.identificador = identificador;
        if (elementos.length != 3) {
            throw new IllegalArgumentException();
        }
        this.elementos = elementos;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Getter de elementos
     * @return Objeto[]
     */
    public Objeto[] getElementos() {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public boolean agregar(Objeto objeto) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public Objeto buscar(String identificador) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public boolean eliminar(String identificador) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public int contar() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Inventario that = (Inventario) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Inventario{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
