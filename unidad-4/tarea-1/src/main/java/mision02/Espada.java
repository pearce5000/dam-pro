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

    public Espada () {}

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

}
