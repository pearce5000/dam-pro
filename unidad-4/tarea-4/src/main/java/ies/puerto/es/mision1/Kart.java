package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase kart
 * @author Daniel Morales
 * @version 1.0.0
 */

// TODO: Documenta esta clase con JavaDoc.
public class Kart {
    private final String identificador;
    private String nombre;
    private final Motor motor;

    // TODO: Implementar y documentar.
    public Kart() {
        this.identificador = UUID.randomUUID().toString();
        this.motor = new Motor();
        this.nombre = "Kart básico";
    }

    // TODO: Implementar y documentar.
    public Kart(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacio");
        }
        this.identificador = identificador;
        this.motor = new Motor();
        this.nombre = "Kart básico";
    }

    // TODO: Implementar y documentar.
    public Kart(String identificador, String nombre, Motor motor) {
        this.identificador = identificador;
        this.nombre = nombre;
        if (motor == null) {
            throw new NullPointerException();
        }
        this.motor = motor;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public String getNombre() {
        return nombre;
    }

    // TODO: Implementar y documentar.
    public Motor getMotor() {
        return motor;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    // TODO: Implementar y documentar.
    public void acelerar(int cantidad) {
        motor.acelerar(cantidad);
    }

    // TODO: Implementar y documentar.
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
