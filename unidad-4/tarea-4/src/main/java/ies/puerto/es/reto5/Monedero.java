package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase monedero de un jugador
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Monedero {
    private final String identificador;
    private int saldo;

    /**
     * Constructor por defecto
     */
    public Monedero() {
        this.identificador = UUID.randomUUID().toString();
        this.saldo = 100;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del monedero
     */
    public Monedero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.saldo = 100;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del monedero
     * @param saldo int saldo actual en el monedero
     */
    public Monedero(String identificador, int saldo) {
        this.identificador = identificador;
        if (saldo < 0) {
            throw new IllegalArgumentException();
        }
        this.saldo = saldo;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de saldo
     * @return int
     */
    public int getSaldo() {
        return saldo;
    }

    /**
     * Funcion gastar cierta cantidad de monedas del saldo
     * @param cantidad int cantidad de monedas a gastar
     * @return boolean true/false
     */
    public boolean gastar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Monedero monedero = (Monedero) object;
        return Objects.equals(identificador, monedero.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Monedero{" +
                "identificador='" + identificador + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
