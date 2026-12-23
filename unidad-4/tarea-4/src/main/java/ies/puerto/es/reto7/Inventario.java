package ies.puerto.es.reto7;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/**
 * Clase inventario de un aventurero
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Inventario {
    private final String identificador;
    private Objeto[] elementos;

    /**
     * Constructor por defecto
     */
    public Inventario() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Objeto[3];
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del inventario
     */
    public Inventario(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Objeto[3];
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del inventario
     * @param elementos Array de Objeto que están en el inventario
     */
    public Inventario(String identificador, Objeto[] elementos) {
        this.identificador = identificador;
        if (elementos.length != 3) {
            throw new IllegalArgumentException();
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
     * @return Objeto[]
     */
    public Objeto[] getElementos() {
        return elementos;
    }

    /**
     * Funcion que añade un objeto nuevo al inventario
     * @param objeto Objeto que se va a añadir
     * @exception IllegalArgumentException si el objeto que se va a añadir es null
     * @return boolean true/false si se ha añadido o no
     */
    public boolean agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                elementos[i] = objeto;
                break;
            }
            if (contar() == elementos.length || objeto.getIdentificador().equals(elementos[i].getIdentificador())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Funcion que busca un objeto especifico
     * @param identificador String identificador del objeto a buscar
     * @return Objeto encontrado
     */
    public Objeto buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (Objeto elemento : elementos) {
            if (identificador.equals(elemento.getIdentificador())) {
                return elemento;
            }
        }
        return null;
    }

    /**
     * Funcion que elimina el objeto seleccionado
     * @param identificador String identificador del objeto que se desea eliminar
     * @return boolean true/false si se ha borrado correctamente
     */
    public boolean eliminar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (identificador.equals(elementos[i].getIdentificador())) {
                elementos[i] = null;
                return true;
            }
        }
        return false;
    }

    /**
     * Funcion que cuenta los objetos del inventario
     * @return int numero de objetos existentes
     */
    public int contar() {
        int contador = 0;
        for(Objeto elemento : elementos) {
            if (elemento != null) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Inventario that = (Inventario) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Inventario{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
