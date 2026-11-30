package mision03;

import mision01.Personaje;

/**
 * Representa un jugador del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Jugador {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().
    String nombre;
    int vida;

    /**
     * Constructor por defecto
     */
    public Jugador () {}

    /**
     * Constructor de la clase
     * @param nombre String nombre del jugador
     * @param vida int vida del jugador
     */
    public Jugador(String nombre, int vida) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void recibirDanio(int cantidad) {
        setVida(getVida() - cantidad);
    }

    public void curar(int cantidad) {
        setVida(getVida() + cantidad);
    }

    public void mostrarVida() {
        System.out.println("Vida: "+getVida());
    }

    @Override
    public String toString() {
        return getNombre()+"| Vida: "+getVida();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Jugador jugador = (Jugador) object;

        if (this.nombre.equals(jugador.getNombre())) {
            return false;
        }

        return true;
    }
}
