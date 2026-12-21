package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase cofre
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Cofre {
    private final String identificador;
    private final Cerradura cerradura;
    private int tesoro;

    /**
     * Constructor por defecto
     */
    public Cofre() {
        this.identificador = UUID.randomUUID().toString();
        this.cerradura = new Cerradura();
        this.tesoro = 50;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del cofre
     */
    public Cofre(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.cerradura = new Cerradura();
        this.tesoro = 50;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del cofre
     * @param cerradura Cerradura del cofre
     * @param tesoro int tesoro dentro del cofre
     */
    public Cofre(String identificador, Cerradura cerradura, int tesoro) {
        this.identificador = identificador;
        if (cerradura == null) {
            throw new NullPointerException();
        }
        this.cerradura = cerradura;
        if (tesoro < 0) {
            throw new IllegalArgumentException();
        }
        this.tesoro = tesoro;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de cerradura
     * @return Cerradura
     */
    public Cerradura getCerradura() {
        return cerradura;
    }

    /**
     * Getter de tesoro
     * @return int
     */
    public int getTesoro() {
        return tesoro;
    }

    /**
     * Funcion intentar abrir el cofre
     * @param intento String intento del codigo
     * @return boolean true/false
     */
    public boolean abrir(String intento) {
        return cerradura.intentarAbrir(intento);
    }

    /**
     * Funcion recoger el tesoro del cofre
     * @return int tesoro
     */
    public int recoger() {
        if (cerradura.getAbierta()) {
            int recompensa = tesoro;
            tesoro = 0;
            return recompensa;
        }
        return 0;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Cofre cofre = (Cofre) object;
        return Objects.equals(identificador, cofre.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Cofre{" +
                "identificador='" + identificador + '\'' +
                ", cerradura=" + cerradura +
                ", tesoro=" + tesoro +
                '}';
    }
}
