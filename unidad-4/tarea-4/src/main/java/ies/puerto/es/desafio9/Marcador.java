package ies.puerto.es.desafio9;

import java.text.DecimalFormat;
import java.util.Objects;
import java.util.UUID;

/**
 * Clase marcador de un torneo
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Marcador {
    private final String identificador;
    private int puntos;

    /**
     * Constructor por defecto
     */
    public Marcador() {
        this.identificador = UUID.randomUUID().toString();
        this.puntos = 0;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del marcador
     */
    public Marcador(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.puntos = 0;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del marcador
     * @param puntos int puntos del marcador
     */
    public Marcador(String identificador, int puntos) {
        this.identificador = identificador;
        if (puntos < 0) {
            throw new IllegalArgumentException();
        }
        this.puntos = puntos;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de puntos
     * @return int
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * Funcion que suma la cantidad de puntos obtenida
     * @param cantidad
     */
    public void sumar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        puntos += cantidad;
    }

    /**
     * Funcion que formatea los puntos y los pasa a String
     * @param puntos int puntos del marcador
     * @return String puntos del marcador formateados
     */
    public static String formatear(int puntos) {
        if (puntos < 0) {
            throw new IllegalArgumentException();
        }
        return String.format("%06d", puntos); // He usado la IA para formatear los puntos de esta forma
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Marcador marcador = (Marcador) object;
        return Objects.equals(identificador, marcador.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Marcador{" +
                "identificador='" + identificador + '\'' +
                ", puntos=" + puntos +
                '}';
    }
}
