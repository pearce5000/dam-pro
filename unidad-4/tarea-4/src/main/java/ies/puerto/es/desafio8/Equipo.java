package ies.puerto.es.desafio8;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/**
 * Clase equipo
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Equipo {
    private final String identificador;
    private Jugador[] elementos;

    /**
     * Constructor por defecto
     */
    public Equipo() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Jugador[3];
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del equipo
     */
    public Equipo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Jugador[3];
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del equipo
     * @param elementos Array de Jugador
     */
    public Equipo(String identificador, Jugador[] elementos) {
        this.identificador = identificador;
        if (elementos == null || elementos.length != 3) {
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
     * @return Jugador[]
     */
    public Jugador[] getElementos() {
        return elementos;
    }

    /**
     * Funcion que añade un jugador al equipo
     * @param objeto Jugador que se desea añadir
     * @return boolean true/false si se ha agregado o no
     */
    public boolean agregar(Jugador objeto) {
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
     * Funcion que busca un jugador especifico en el equipo
     * @param identificador String valor unico del jugador
     * @return Jugador con el identificador definido
     */
    public Jugador buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (Jugador elemento : elementos) {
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
     * Funcion que elimina un jugador especifico del equipo
     * @param identificador String valor unico del equipo
     * @return boolean true/false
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
     * Funcion que cuenta los jugadores del equipo
     * @return int numero de jugadores
     */
    public int contar() {
        int contador = 0;
        for (Jugador elemento : elementos) {
            if (elemento != null) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Funcion que calcula la cantidad de puntos totales del equipo
     * @return long total de puntos
     */
    public long totalPuntos() {
        long iTotalPuntos = 0;
        for (Jugador elemento : elementos) {
            if (elemento == null) {
                continue;
            }
            iTotalPuntos += elemento.getPuntos();
        }
        return iTotalPuntos;
    }

    /**
     * Funcion que determina que jugador consiguio mas puntos
     * @return Jugador que tiene la mayor puntuacion
     */
    public Jugador mejorJugador() {
        int mayorPuntuacion = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                continue;
            }
            if (elementos[i].getPuntos() > mayorPuntuacion) {
                mayorPuntuacion = elementos[i].getPuntos();
            }
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                continue;
            }
            if (elementos[i].getPuntos() == mayorPuntuacion) {
                return elementos[i];
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Equipo equipo = (Equipo) object;
        return Objects.equals(identificador, equipo.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
