package mision02;

/**
 * Representa una espada del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Espada {
    String nombre;
    String material;
    int danio;

    /**
     * Constructor por defecto
     */
    public Espada () {}

    /**
     * Constructor de la clase
     * @param nombre String nombre de la espada
     * @param material String material de la espada
     * @param danio int danio de la espada
     */
    public Espada(String nombre, String material, int danio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("El material no puede estar vacio");
        }
        if (danio < 1) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        this.nombre = nombre;
        this.material = material;
        this.danio = danio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    public void mostrarInformacion() {
        System.out.println(getNombre()+" - "+getMaterial()+" - "+getDanio()+" de daño");
    }

    @Override
    public String toString() {
        return getNombre()+" | Material: "+getMaterial()+" | Daño: "+getDanio();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Espada espada = (Espada) object;

        if (this.nombre.equals(espada.getNombre())) {
            return false;
        }

        return true;
    }
}
