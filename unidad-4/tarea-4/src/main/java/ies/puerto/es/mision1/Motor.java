package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase motor de un kart
 * @author Daniel Morales
 * @version 1.0.0
 */

// TODO: Documenta esta clase con JavaDoc.
public class Motor {
    private final String identificador;
    private final int velocidadMaxima;
    private int velocidad;

    /**
     * Constructor por defecto
     */
    public Motor() {
        this.identificador = UUID.randomUUID().toString();
        this.velocidadMaxima = 80;
        this.velocidad = 0;
    }

    /**
     * Constructor de la clase con un identificador
     * @param identificador String valor unico del motor
     */
    public Motor(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacio");
        }
        this.identificador = identificador;
        this.velocidadMaxima = 80;
        this.velocidad = 0;
    }

    /**
     * Constructor de la clase con todos los parametros
     * @param identificador String valor unico del motor
     * @param velocidadMaxima int velocidad maxima del motor
     * @param velocidad int velocidad actual del motor
     */
    public Motor(String identificador, int velocidadMaxima, int velocidad) {
        this.identificador = identificador;
        if (velocidadMaxima < 0) {
            throw new IllegalArgumentException("La velocidad maxima debe ser positiva");
        }
        this.velocidadMaxima = velocidadMaxima;
        if (velocidad < 0 || velocidad > getVelocidadMaxima()) {
            throw new IllegalArgumentException("La velocidad no es valida");
        }
        this.velocidad = velocidad;
    }

    /**
     * Getter del identificador
     * @return String
     */
    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Getter de la velocidad maxima
     * @return int
     */
    public int getVelocidadMaxima() {
        return this.velocidadMaxima;
    }

    /**
     * Getter de la velocidad
     * @return int
     */
    public int getVelocidad() {
        return this.velocidad;
    }

    /**
     * Funcion que incrementa la velocidad del motor
     * @param cantidad int valor en el que se incrementa la velocidad
     */
    public void acelerar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad + velocidad > velocidadMaxima) {
            velocidad = velocidadMaxima;
            return;
        }
        velocidad = velocidad + cantidad;
    }

    /**
     * Funcion que reduce la velocidad del motor
     * @param cantidad int valor en el que se reduce la velocidad
     */
    public void frenar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (velocidad - cantidad < 0) {
            velocidad = 0;
            return;
        }
        velocidad = velocidad - cantidad;
    }

    /**
     * Funcion que realiza la comparacion de dos elementos
     * @param otro objeto a comparar
     * @return boolean true/false
     */
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Motor otroMotor = (Motor) otro;
        if (!this.identificador.equals(otroMotor.getIdentificador())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Motor{" +
                "identificador='" + identificador + '\'' +
                ", velocidadMaxima=" + velocidadMaxima +
                ", velocidad=" + velocidad +
                '}';
    }
}
