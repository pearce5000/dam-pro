package ies.puerto.es.desafio8;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase jugador de un equipo
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Jugador {
    private final String identificador;
    private int puntos;

    /**
     * Constructor por defecto
     */
    public Jugador() {
        this.identificador = UUID.randomUUID().toString();;
        this.puntos = 0;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del jugador
     */
    public Jugador(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.puntos = 0;
    }

    /**
     * Connstructor con todos los paramtros
     * @param identificador String valor unico del jugador
     * @param puntos int puntos que ha conseguido el jugador
     */
    public Jugador(String identificador, int puntos) {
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
     * Funcion que suma la cantidad de puntos adquirida
     * @param cantidad cantidad de puntos conseguida
     */
    public void sumar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        puntos += cantidad;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Jugador jugador = (Jugador) object;
        return Objects.equals(identificador, jugador.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "identificador='" + identificador + '\'' +
                ", puntos=" + puntos +
                '}';
    }
}
