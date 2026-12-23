package ies.puerto.es.desafio9;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase partida de un torneo
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Partida {
    private final String identificador;
    private Marcador marcador;

    /**
     * Constructor por defecto
     */
    public Partida() {
        this.identificador = UUID.randomUUID().toString();
        this.marcador = new Marcador();
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico de la partida
     */
    public Partida(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.marcador = new Marcador();
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico de la partida
     * @param marcador Marcador de la partida
     */
    public Partida(String identificador, Marcador marcador) {
        this.identificador = identificador;
        if (marcador == null) {
            throw new NullPointerException();
        }
        this.marcador = marcador;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de marcador
     * @return Marcador
     */
    public Marcador getMarcador() {
        return marcador;
    }

    /**
     * Funcion que suma la puntuacion de la partida al marcador
     * @param cantidad int cantidad de puntos de la partida
     */
    public void sumar(int cantidad) {
        marcador.sumar(cantidad);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Partida partida = (Partida) object;
        return Objects.equals(identificador, partida.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Partida{" +
                "identificador='" + identificador + '\'' +
                ", marcador=" + marcador +
                '}';
    }
}
