package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase robot
 * @author Daniel Morales
 * @version 1.0.0
 */
public class Robot {
    private final String identificador;
    private String nombre;
    private int sector;
    private final Bateria bateria;

    /**
     * Constructor por defecto
     */
    public Robot() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Robot";
        this.sector = 0;
        this.bateria = new Bateria();
    }

    /**
     * Constructor con identificador
     * @param identificador String valor unico del robot
     */
    public Robot(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Robot";
        this.sector = 0;
        this.bateria = new Bateria();
    }

    /**
     * Constructor con todos los parametros
     * @param identificador String valor unico del robot
     * @param nombre String nombre del robot
     * @param sector int sector en el que se encuentra el robot
     * @param bateria int bateria del robot
     */
    public Robot(String identificador, String nombre, int sector, Bateria bateria) {
        this.identificador = identificador;
        setNombre(nombre);
        if (sector < 0) {
            throw new IllegalArgumentException();
        }
        this.sector = sector;
        if (bateria == null) {
            throw new NullPointerException();
        }
        this.bateria = bateria;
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
     * Getter de sector
     * @return int
     */
    public int getSector() {
        return sector;
    }

    /**
     * Getter de bateria
     * @return Bateria
     */
    public Bateria getBateria() {
        return bateria;
    }

    /**
     * Setter de nombre
     * @param nombre String nombre del robot
     * @exception IllegalArgumentException excepcion si el nombre es null o blank
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    /**
     * Funcion mover el robot de un sector al siguiente
     * @return boolean true/false
     */
    public boolean mover() {
        if (sector == Integer.MAX_VALUE || bateria.getEnergia() == 0) {
            return false;
        }
        sector++;
        bateria.consumir(1);
        return true;
    }

    /**
     * Funcion recargar la bateria del robot
     * @param cantidad int cantidad de energia recargada
     */
    public void recargar(int cantidad) {
        bateria.recargar(cantidad);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Robot robot = (Robot) object;
        return Objects.equals(identificador, robot.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Robot{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", sector=" + sector +
                ", bateria=" + bateria +
                '}';
    }
}
