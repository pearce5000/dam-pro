package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase arma de una nave
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Arma {
    private final String identificador;
    private int danio;
    private int municion;

    /**
     * Constructor por defecto
     */
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.municion = 5;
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
        this.municion = 5;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador, int danio, int municion) {
        this.identificador = identificador;
        if (danio < 0) {
            throw new IllegalArgumentException();
        }
        this.danio = danio;
        if (municion < 0) {
            throw new IllegalArgumentException();
        }
        this.municion = municion;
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
     * Getter de municion
     * @return int
     */
    public int getMunicion() {
        return municion;
    }

    /**
     * Funcion que dispara el arma
     * @return int
     */
    public int disparar() {
        if (municion == 0) {
            return 0;
        }
        municion--;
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
                ", municion=" + municion +
                '}';
    }
}
