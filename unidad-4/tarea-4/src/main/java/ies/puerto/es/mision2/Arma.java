package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase arma de un guerrero
 * @author Daniel Morales
 * @version 1.0.0
 */

// TODO: Documenta esta clase con JavaDoc.
public class Arma {
    private final String identificador;
    private final int danio;
    private int durabilidad;

    /**
     * Constructor por defecto
     */
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.durabilidad = 3;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del arma
     */
    public Arma(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.danio = 20;
        this.durabilidad = 3;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del arma
     * @param danio int danio del arma
     * @param durabilidad int durabilidad del arma
     */
    public Arma(String identificador, int danio, int durabilidad) {
        this.identificador = identificador;
        if (danio <= 0) {
            throw new IllegalArgumentException();
        }
        this.danio = danio;
        if (durabilidad < 0) {
            throw new IllegalArgumentException();
        }
        this.durabilidad = durabilidad;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de danio
     * @return int
     */
    public int getDanio() {
        return danio;
    }

    /**
     * Getter de durabilidad
     * @return int
     */
    public int getDurabilidad() {
        return durabilidad;
    }

    /**
     * Funcion de ataque con el arma
     * @return int danio del ataque
     */
    public int atacar() {
        if (durabilidad <= 0) {
            return 0;
        }
        durabilidad--;
        return danio;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Arma arma = (Arma) object;
        return Objects.equals(identificador, arma.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Arma{" +
                "identificador='" + identificador + '\'' +
                ", danio=" + danio +
                ", durabilidad=" + durabilidad +
                '}';
    }
}
