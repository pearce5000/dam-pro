package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase objeto
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Objeto {
    private final String identificador;
    private String nombre;

    /**
     * Constructor por defecto
     */
    public Objeto() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Gema";
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del objeto
     */
    public Objeto(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Gema";
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del objeto
     * @param nombre SString nombre del objeto
     */
    public Objeto(String identificador, String nombre) {
        this.identificador = identificador;
        setNombre(nombre);
    }

    /**
     * Getter del identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter del nombre
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Setter de nombre
     * @param nombre String nombre del objeto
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
        Objeto objeto = (Objeto) object;
        return Objects.equals(identificador, objeto.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Objeto{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
