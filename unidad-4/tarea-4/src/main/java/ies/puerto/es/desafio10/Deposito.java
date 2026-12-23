package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase deposito de una nave
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Deposito {
    private final String identificador;
    private int capacidad;
    private int combustible;

    /**
     * Consstructor por defecto
     */
    public Deposito() {
        this.identificador = UUID.randomUUID().toString();
        this.capacidad = 10;
        this.combustible = 10;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del deposito
     */
    public Deposito(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.capacidad = 10;
        this.combustible = 10;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del deposito
     * @param capacidad int capacidad maxima del deposito
     * @param combustible int combustible actual del deposito
     */
    public Deposito(String identificador, int capacidad, int combustible) {
        this.identificador = identificador;
        if (capacidad < 0) {
            throw new IllegalArgumentException();
        }
        this.capacidad = capacidad;
        if (combustible < 0 || combustible > capacidad) {
            throw new IllegalArgumentException();
        }
        this.combustible = combustible;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de capacidad
     * @return int
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Getter de combustible
     * @return int
     */
    public int getCombustible() {
        return combustible;
    }

    /**
     * Funcion que consume el combustible del deposito
     * @param cantidad int cantidad que se va a consumir
     */
    public boolean consumir(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > combustible) {
            return false;
        }
        combustible -= cantidad;
        return true;
    }

    /**
     * Funcion que recarga el combustible del deposito
     * @param cantidad int cantidad que se va a recargar
     */
    public void recargar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad + combustible > capacidad) {
            combustible = capacidad;
        }
        combustible += cantidad;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Deposito deposito = (Deposito) object;
        return Objects.equals(identificador, deposito.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Deposito{" +
                "identificador='" + identificador + '\'' +
                ", capacidad=" + capacidad +
                ", combustible=" + combustible +
                '}';
    }
}
