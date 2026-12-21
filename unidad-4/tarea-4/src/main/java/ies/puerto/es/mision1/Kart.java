package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase kart
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Kart {
    private final String identificador;
    private String nombre;
    private final Motor motor;

    /**
     * Constructor por defecto
     */
    public Kart() {
        this.identificador = UUID.randomUUID().toString();
        this.motor = new Motor();
        this.nombre = "Kart básico";
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del kart
     */
    public Kart(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacio");
        }
        this.identificador = identificador;
        this.motor = new Motor();
        this.nombre = "Kart básico";
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del kart
     * @param nombre String nombre del kart
     * @param motor Motor del kart
     */
    public Kart(String identificador, String nombre, Motor motor) {
        this.identificador = identificador;
        this.nombre = nombre;
        if (motor == null) {
            throw new NullPointerException();
        }
        this.motor = motor;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de nombre
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter de motor
     * @return Motor
     */
    public Motor getMotor() {
        return motor;
    }

    /**
     * Setter de nombre
     * @param nombre String nombre del kart
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    /**
     * Funcion que incrementa la velocidad del motor
     * @param cantidad int valor en el que se incrementa la velocidad
     */
    public void acelerar(int cantidad) {
        motor.acelerar(cantidad);
    }

    /**
     * Funcion que reduce la velocidad del motor
     * @param cantidad int valor en el que se reduce la velocidad
     */
    public void frenar(int cantidad) {
        motor.frenar(cantidad);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Kart kart = (Kart) object;
        return Objects.equals(identificador, kart.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Kart{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", motor=" + motor +
                '}';
    }
}
