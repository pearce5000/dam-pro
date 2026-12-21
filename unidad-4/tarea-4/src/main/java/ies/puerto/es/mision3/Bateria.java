package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase bateria de un robot
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Bateria {
    private final String identificador;
    private final int capacidad;
    private int energia;

    /**
     * Constructor por defecto
     */
    public Bateria() {
        this.identificador = UUID.randomUUID().toString();
        this.capacidad = 10;
        this.energia = 10;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico de la bateria
     */
    public Bateria(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.capacidad = 10;
        this.energia = 10;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico de la bateria
     * @param capacidad int capacidad maxima de la bateria
     * @param energia int energia actual de la bateria
     */
    public Bateria(String identificador, int capacidad, int energia) {
        this.identificador = identificador;
        if (capacidad < 0) {
            throw new IllegalArgumentException();
        }
        this.capacidad = capacidad;
        if (energia < 0 || energia > capacidad) {
            throw new IllegalArgumentException();
        }
        this.energia = energia;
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
     * Getter de energia
     * @return int
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * Funcion que consume la energia de la bateria
     * @param cantidad int cantidad de energia consumida
     * @return boolean true/false
     */
    public boolean consumir(int cantidad) {
        if (cantidad < 0 || cantidad > getEnergia()) {
            return false;
        }
        energia -= cantidad;
        return true;
    }

    /**
     * Funcion que recarga la energia de la bateria
     * @param cantidad int cantidad de energia recargada
     */
    public void recargar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad + energia > capacidad) {
            energia = capacidad;
            return;
        }
        energia += cantidad;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Bateria bateria = (Bateria) object;
        return Objects.equals(identificador, bateria.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Bateria{" +
                "identificador='" + identificador + '\'' +
                ", capacidad=" + capacidad +
                ", energia=" + energia +
                '}';
    }
}
