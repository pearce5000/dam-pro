package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Arma {
    private final String identificador;
    private final int danio;
    private int durabilidad;

    // TODO: Implementar y documentar.
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.durabilidad = 3;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.danio = 20;
        this.durabilidad = 3;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador, int danio, int durabilidad) {
        this.identificador = identificador;
        if (danio <= 0) {
            throw new IllegalArgumentException();
        }
        this.danio = danio;
        if (durabilidad <= 0) {
            throw new IllegalArgumentException();
        }
        this.durabilidad = durabilidad;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public int getDanio() {
        return danio;
    }

    // TODO: Implementar y documentar.
    public int getDurabilidad() {
        return durabilidad;
    }

    // TODO: Implementar y documentar.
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
