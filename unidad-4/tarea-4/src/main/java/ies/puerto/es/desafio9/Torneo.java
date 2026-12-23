package ies.puerto.es.desafio9;

import ies.puerto.es.desafio8.Jugador;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/**
 * Clase torneo
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Torneo {
    private final String identificador;
    private Partida[] elementos;

    /**
     * Constructor por defecto
     */
    public Torneo() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Partida[3];
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del torneo
     */
    public Torneo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Partida[3];
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del torneo
     * @param elementos Array de Partida que componen el torneo
     */
    public Torneo(String identificador, Partida[] elementos) {
        this.identificador = identificador;
        if (elementos == null) {
            throw new NullPointerException();
        }
        this.elementos = elementos;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de elementos
     * @return Partida[]
     */
    public Partida[] getElementos() {
        return elementos;
    }

    /**
     * Funcion que añade una partida al torneo
     * @param objeto Partida que se desea agregar
     * @return boolean true/false si se ha añadido la partida
     */
    public boolean agregar(Partida objeto) {
        if (objeto == null) {
            throw new NullPointerException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                elementos[i] = objeto;
                break;
            }
            if (elementos[i].getIdentificador().equals(objeto.getIdentificador())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Funcion que busca una partida concreta del torneo
     * @param identificador String valor unico de la partida
     * @return Partida deseada
     */
    public Partida buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (Partida elemento : elementos) {
            if (elemento == null) {
                continue;
            }
            if (identificador.equals(elemento.getIdentificador())) {
                return elemento;
            }
        }
        return null;
    }

    /**
     * Funcion que elimina una partida concreta del torneo
     * @param identificador String valor unico de la partida
     * @return boolean true/false si se ha borrado la partida
     */
    public boolean eliminar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                continue;
            }
            if (identificador.equals(elementos[i].getIdentificador())) {
                elementos[i] = null;
                return true;
            }
        }
        return false;
    }

    /**
     * Funcion que cuenta las partidas existentes en el torneo
     * @return int numero de partidas
     */
    public int contar() {
        int contador = 0;
        for (Partida elemento : elementos) {
            if (elemento != null) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Funcion que calcula el total de puntos de todas las partidas
     * @return long numero de puntos totales del torneo
     */
    public long totalPuntos() {
        long iTotalPuntos = 0;
        for (Partida elemento : elementos) {
            if (elemento == null) {
                continue;
            }
            iTotalPuntos += elemento.getMarcador().getPuntos();
        }
        return iTotalPuntos;
    }

    /**
     * Funcion que determina la cantidad de puntos maxima hechos en una unica partida del torneo
     * @return int numero de puntos
     */
    public int maximo() {
        int iPuntos = 0;
        for (Partida elemento: elementos) {
            if (elemento == null) {
                continue;
            }
            if (iPuntos < elemento.getMarcador().getPuntos()) {
                iPuntos = elemento.getMarcador().getPuntos();
            }
        }
        return iPuntos;
    }

    /**
     * Funcion que calcula la media de puntos por partida del torneo
     * @return double media de puntos
     */
    public double media() {
        return (double) totalPuntos() / contar();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Torneo torneo = (Torneo) object;
        return Objects.equals(identificador, torneo.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Torneo{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
