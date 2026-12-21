package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase escudo de una nave
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Escudo {
    private final String identificador;
    private int resistencia;

    /**
     * Constructor por defecto
     */
    public Escudo() {
        this.identificador = UUID.randomUUID().toString();
        this.resistencia = 50;
    }

    /**
     * Constructor con identificacion
     * @param identificador String valor unico del escudo
     */
    public Escudo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.resistencia = 50;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del escudo
     * @param resistencia int resistencia del escudo
     */
    public Escudo(String identificador, int resistencia) {
        this.identificador = identificador;
        if (resistencia < 0) {
            throw new IllegalArgumentException();
        }
        this.resistencia = resistencia;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de resistencia
     * @return int
     */
    public int getResistencia() {
        return resistencia;
    }

    /**
     * Funcion de absorber danio con el escudo
     * @param impacto int danio recibido al escudo
     * @return int resistencia restante del escudo
     */
    public int absorber(int impacto) {
        if (impacto < 0) {
            throw new IllegalArgumentException();
        }
        if (resistencia > impacto) {
            resistencia -= impacto;
            return 0;
        }
        int danio = impacto - resistencia;
        resistencia = 0;
        return danio;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Escudo escudo = (Escudo) object;
        return Objects.equals(identificador, escudo.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Escudo{" +
                "identificador='" + identificador + '\'' +
                ", resistencia=" + resistencia +
                '}';
    }
}
