package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase nave
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Nave {
    private final String identificador;
    private Motor motor;
    private Deposito deposito;

    /**
     * Constructor por defecto
     */
    public Nave() {
        this.identificador = UUID.randomUUID().toString();
        this.motor = new Motor();
        this.deposito = new Deposito();
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico de la nave
     */
    public Nave(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.motor = new Motor();
        this.deposito = new Deposito();
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico de la nave
     * @param motor Motor de la nave
     * @param deposito Deposito de la nave
     */
    public Nave(String identificador, Motor motor, Deposito deposito) {
        this.identificador = identificador;
        if (motor == null) {
            throw new NullPointerException();
        }
        this.motor = motor;
        if (deposito == null) {
            throw new NullPointerException();
        }
        this.deposito = deposito;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Motor getMotor() {
        return motor;
    }

    // TODO: Implementar y documentar.
    public Deposito getDeposito() {
        return deposito;
    }

    /**
     * Funcion para despegar la nave
     * @return boolean true/false si se ha despegado
     */
    public boolean despegar() {
        if (!motor.getEncendido() || deposito.getCombustible() < 3) {
            return false;
        }
        deposito.consumir(3);
        return true;
    }

    /**
     * Funcion para aterrizar la nave
     */
    public void aterrizar() {
        motor.apagar();
    }

    /**
     * Funcion para repostar el combustible del deposito
     * @param cantidad int cantidad que se va a repostar
     * @return boolean trrue/false si se ha repostado
     */
    public boolean repostar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (motor.getEncendido()) {
            return false;
        }
        deposito.recargar(cantidad);
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Nave nave = (Nave) object;
        return Objects.equals(identificador, nave.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Nave{" +
                "identificador='" + identificador + '\'' +
                ", motor=" + motor +
                ", deposito=" + deposito +
                '}';
    }
}
