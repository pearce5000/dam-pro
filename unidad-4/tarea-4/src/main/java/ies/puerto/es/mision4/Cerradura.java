package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase cerradura de un cofre
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Cerradura {
    private final String identificador;
    private final String codigo;
    private boolean abierta;

    /**
     * Constructor por defecto
     */
    public Cerradura() {
        this.identificador = UUID.randomUUID().toString();
        this.codigo = "0000";
        this.abierta = false;
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico de la cerradura
     */
    public Cerradura(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.codigo = "0000";
        this.abierta = false;
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico de la cerradura
     * @param codigo String codigo que abre la cerradura
     * @param abierta boolean true/false si está abierta o no
     */
    public Cerradura(String identificador, String codigo, boolean abierta) {
        this.identificador = identificador;
        if (codigo == null || codigo.isBlank() || codigo.length() != 4) {
            throw new IllegalArgumentException();
        }
        try {
            Integer.valueOf(codigo);
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo;
        this.abierta = abierta;
    }

    /**
     * Getter de identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter de codigo
     * @return String
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Getter de abierta
     * @return boolean true/false
     */
    public boolean getAbierta() {
        return abierta;
    }

    /**
     * Funcion intento de abrir la cerradura del cofre
     * @param intento String intento de intreoducir el codigo correcto
     * @return
     */
    public boolean intentarAbrir(String intento) {
        if (intento.equals(codigo)) {
            abierta = true;
            return true;
        }
        return false;
    }

    /**
     * Funcion cerrar la cerradura del cofre
     */
    public void cerrar() {
        abierta = false;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Cerradura cerradura = (Cerradura) object;
        return Objects.equals(identificador, cerradura.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Cerradura{" +
                "identificador='" + identificador + '\'' +
                ", codigo='" + codigo + '\'' +
                ", abierta=" + abierta +
                '}';
    }
}
