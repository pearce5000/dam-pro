package ies.puerto.es.desafio10;


import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/**
 * Clase estacion espacial
 * @author Daniel Morales
 * @version 1.0.0
 */
public class EstacionEspacial {
    private final String identificador;
    private Nave[] elementos;

    /**
     * Constructor por defecto
     */
    public EstacionEspacial() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Nave[3];
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico de la estacion espacial
     */
    public EstacionEspacial(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Nave[3];
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico de la estacion espacial
     * @param elementos Array de Nave en la estacioon espacial
     */
    public EstacionEspacial(String identificador, Nave[] elementos) {
        this.identificador = identificador;
        if (elementos == null || elementos.length != 3) {
            throw new NullPointerException();
        }
        this.elementos = elementos;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Nave[] getElementos() {
        return elementos;
    }

    /**
     * Funcion que agrega una nave a la estacion espacial
     * @param objeto Nave que se desea agregar
     * @return boolean true/false si se ha añadido
     */
    public boolean agregar(Nave objeto) {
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
     * Funcion que busca una nave especifica
     * @param identificador String valor unico de la nave
     * @return Nave deseada
     */
    public Nave buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (Nave elemento : elementos) {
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
     * Funcion que elimina una nave concreta
     * @param identificador String valor unico de la nave
     * @return boolean true/false si se ha eliminado la nave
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
     * Funcion que cuenta las naves que hay en la estacion espacial
     * @return int numero de naves
     */
    public int contar() {
        int contador = 0;
        for (Nave elemento : elementos) {
            if (elemento != null) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Funcion que autoriza el despegue a una nave especifica
     * @param identificador String valor unico de la nave
     * @return boolean true/false si se ha autorizado el despegue
     */
    public boolean autorizarDespegue(String identificador) {
         if (buscar(identificador) == null) {
             return false;
         }
        for (Nave elemento : elementos) {
            if (elemento == null) {
                continue;
            }
            if (buscar(identificador).getIdentificador().equals(elemento.getIdentificador())) {
                elemento.getMotor().encender();
                elemento.despegar();
            }
        }
        return true;
    }

    /**
     * Funcion que hace que una nave especifica reposte combustible
     * @param identificador String valor unico de la nave
     * @param cantidad int cantidad de combustible a repostar
     * @return boolean true/false si se ha repostado la nave
     */
    public boolean repostar(String identificador, int cantidad) {
        if (buscar(identificador) == null) {
            return false;
        }
        for (Nave elemento : elementos) {
            if (elemento.getIdentificador().equals(identificador)) {
                elemento.repostar(cantidad);
            }
        }
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        EstacionEspacial that = (EstacionEspacial) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "EstacionEspacial{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
