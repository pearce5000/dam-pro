package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase aventurero
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Aventurero {
    private final String identificador;
    private Inventario inventario;

    /**
     * Constructor por defecto
     */
    public Aventurero() {
        this.identificador = UUID.randomUUID().toString();
        this.inventario = new Inventario();
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del aventurero
     */
    public Aventurero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.inventario = new Inventario();
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del aventurero
     * @param inventario Inventario del aventurero
     */
    public Aventurero(String identificador, Inventario inventario) {
        this.identificador = identificador;
        if (inventario == null) {
            throw new NullPointerException();
        }
        this.inventario = inventario;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de inventario
     * @return Inventario
     */
    public Inventario getInventario() {
        return inventario;
    }

    /**
     * Funcion que recoge y añade un objeto al inventario
     * @param objeto Objeto a recoger
     * @return boolean true/false si se ha añadido o no
     */
    public boolean recoger(Objeto objeto) {
        return inventario.agregar(objeto);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Aventurero that = (Aventurero) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Aventurero{" +
                "identificador='" + identificador + '\'' +
                ", inventario=" + inventario +
                '}';
    }
}
