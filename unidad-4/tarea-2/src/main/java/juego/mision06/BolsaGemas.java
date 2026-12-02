package juego.mision06;

public class BolsaGemas {
    // TODO: Declara los atributos indicados en el enunciado.
    private String propietario;
    private int capacidad;
    private int gemas;

    public BolsaGemas() {}

    public BolsaGemas(String propietario, int capacidad) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.capacidad = capacidad;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getGemas() {
        return gemas;
    }

    public void setGemas(int gemas) {
        this.gemas = gemas;
    }

    public boolean guardar(int cantidad) {
        throw new UnsupportedOperationException("Misión pendiente");
    }

    public boolean retirar(int cantidad) {
        throw new UnsupportedOperationException("Misión pendiente");
    }

    // TODO: Sobrescribe toString(), equals(Object) y hashCode().

}
