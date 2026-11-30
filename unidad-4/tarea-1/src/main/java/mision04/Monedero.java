package mision04;

/**
 * Representa un monedero del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class Monedero {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().
    private String propietario;
    private int monedas;

    /**
     * Constructor por defecto
     */
    public Monedero () {}


    public Monedero(String propietario) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario no puede estar vacio");
        }
        this.propietario = propietario;
        monedas = 100;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public int getMonedas() {
        return monedas;
    }


    public void ganarMonedas(int cantidad) {
        if (cantidad < 1) {
            System.out.println("La cantidad debe ser positiva");
            return;
        }
        monedas=getMonedas()+cantidad;
    }

    public void gastarMonedas(int cantidad) {
        if (cantidad < 0 || cantidad > getMonedas()) {
            System.out.println("Compra rechazada");
            return;
        }
        monedas=getMonedas()-cantidad;
    }

    @Override
    public String toString() {
        return getPropietario()+" | Monedas: "+getMonedas();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Monedero monedero = (Monedero) object;

        if (this.propietario.equals(monedero.getPropietario())) {
            return false;
        }

        return true;
    }
}
