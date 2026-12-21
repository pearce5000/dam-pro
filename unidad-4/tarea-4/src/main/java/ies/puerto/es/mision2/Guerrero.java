package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase guerrero
 * @author Daniel Morales
 * @version 1.0.0
 */

// TODO: Documenta esta clase con JavaDoc.
public class Guerrero {
    private final String identificador;
    private String nombre;
    private final Arma arma;

    // TODO: Implementar y documentar.
    public Guerrero() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Guerrero";
        this.arma = new Arma();
    }

    // TODO: Implementar y documentar.
    public Guerrero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Guerrero";
        this.arma = new Arma();
    }

    // TODO: Implementar y documentar.
    public Guerrero(String identificador, String nombre, Arma arma) {
        this.identificador = identificador;
        setNombre(nombre);
        if (arma == null) {
            throw new NullPointerException();
        }
        this.arma = arma;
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
    public Arma getArma() {
        return arma;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    // TODO: Implementar y documentar.
    public int atacar() {
        return arma.atacar();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Guerrero guerrero = (Guerrero) object;
        return Objects.equals(identificador, guerrero.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Guerrero{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", arma=" + arma +
                '}';
    }
}
