package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase motor de una nave
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Motor {
    private final String identificador;
    private boolean encendido;

    /**
     * Constructor por defecto
     */
    public Motor() {
        this.identificador = UUID.randomUUID().toString();
        this.encendido = false;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del motor
     */
    public Motor(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.encendido = false;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del motor
     * @param encendido boolean true/false si el motor esta encendido
     */
    public Motor(String identificador, boolean encendido) {
        this.identificador = identificador;
        this.encendido = encendido;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public boolean getEncendido() {
        return encendido;
    }

    /**
     * Funcion que enciende el motor
     */
    public void encender() {
        encendido = true;
    }

    /**
     * Funcion que apaga el motor
     */
    public void apagar() {
        encendido = false;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Motor motor = (Motor) object;
        return Objects.equals(identificador, motor.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Motor{" +
                "identificador='" + identificador + '\'' +
                ", encendido=" + encendido +
                '}';
    }
}
