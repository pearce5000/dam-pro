package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase producto
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Producto {
    private final String identificador;
    private String nombre;
    private int precio;

    /**
     * Constructor por defecto
     */
    public Producto() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Poción";
        this.precio = 30;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del producto
     */
    public Producto(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Poción";
        this.precio = 30;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del producto
     * @param nombre String nombre del producto
     * @param precio int precio del producto
     */
    public Producto(String identificador, String nombre, int precio) {
        this.identificador = identificador;
        setNombre(nombre);
        if (precio <= 0) {
            throw new IllegalArgumentException();
        }
        this.precio = precio;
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
     * Getter de precio
     * @return int
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Setter de nombre
     * @param nombre String nombre del producto
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Producto producto = (Producto) object;
        return Objects.equals(identificador, producto.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
