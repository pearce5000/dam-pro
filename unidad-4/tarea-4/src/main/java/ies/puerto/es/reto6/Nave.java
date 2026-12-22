package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Nave {
    private final String identificador;
    private int vida;
    private Arma arma;
    private Escudo escudo;

    /**
     * Constructor por defecto
     */
    public Nave() {
        this.identificador = UUID.randomUUID().toString();
        this.vida = 100;
        this.arma = new Arma();
        this.escudo = new Escudo();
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
        this.vida = 100;
        this.arma = new Arma();
        this.escudo = new Escudo();
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico de la nave
     * @param vida int vida de la nave
     * @param arma Arma de la nave
     * @param escudo Escudo de la nave
     */
    public Nave(String identificador, int vida, Arma arma, Escudo escudo) {
        this.identificador = identificador;
        if (vida < 0 || vida > 100) {
            throw new IllegalArgumentException();
        }
        this.vida = vida;
        if (arma == null) {
            throw new NullPointerException();
        }
        this.arma = arma;
        if (escudo == null) {
            throw new NullPointerException();
        }
        this.escudo = escudo;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de vida
     * @return int
     */
    public int getVida() {
        return vida;
    }

    /**
     * Getter de arma
     * @return Arma
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Getter de escudo
     * @return Escudo
     */
    public Escudo getEscudo() {
        return escudo;
    }

    /**
     * Funcion que hace que la nave dispare
     * @return int danio del impacto
     */
    public int disparar() {
        if (vida == 0) {
            return 0;
        }
        return arma.disparar();
    }

    /**
     * Funcion para recibir un impacto
     * @param impacto int danio del impacto
     */
    public void recibirImpacto(int impacto) {
        int danio = escudo.absorber(impacto);
        if (vida - danio < 0) {
            vida = 0;
            return;
        }
        vida -= danio;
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
                ", vida=" + vida +
                ", arma=" + arma +
                ", escudo=" + escudo +
                '}';
    }
}
