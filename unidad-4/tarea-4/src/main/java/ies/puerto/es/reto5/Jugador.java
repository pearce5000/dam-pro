package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase jugador
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Jugador {
    private final String identificador;
    private String nombre;
    private Monedero monedero;

    /**
     * Constructor por defecto
     */
    public Jugador() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Jugador";
        this.monedero = new Monedero();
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
        this.nombre = "Jugador";
        this.monedero = new Monedero();
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del jugador
     * @param nombre String nombre del jugador
     * @param monedero Monedero del jugador
     */
    public Jugador(String identificador, String nombre, Monedero monedero) {
        this.identificador = identificador;
        setNombre(nombre);
        if (monedero == null) {
            throw new NullPointerException();
        }
        this.monedero = monedero;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de nombre
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter de monedero
     * @return Monedero
     */
    public Monedero getMonedero() {
        return monedero;
    }

    /**
     * Setter de nombre
     * @param nombre String nombre del jugador
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    /**
     *
     * @param producto
     * @return
     */
    public boolean comprar(Producto producto) {
        if (producto == null) {
            throw new NullPointerException();
        }
        if (monedero.getSaldo() < producto.getPrecio()) {
            return false;
        }
        monedero.gastar(producto.getPrecio());
        return true;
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
                ", nombre='" + nombre + '\'' +
                ", monedero=" + monedero +
                '}';
    }
}
