package ies.puerto.es.mision1;


public final class Kart {
    private final String id;
    private final String nombre;
    private int velocidad;
    private final int velocidadMaxima;

    /**
     * Constructor por defecto
     */
    public Kart() {
        id = "KART-"+hashCode();
        nombre = "Kart básico";
        velocidadMaxima = 90;
        this.velocidad = 0;
    }

    /**
     * Constructor con el identificador del kart
     * @param sId String identificador unico del kart
     */
    public Kart(String sId) {
        this(sId, "Kart básico",0, 90);
    }

    /**
     * Constructor con todas las propiedades
     * @param id String indentificador del kart
     * @param nombre String nombre del kart
     * @param velocidadMaxima int velocidad del kart
     */
    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id, nombre, 0, velocidadMaxima);

    }

    /**
     * Constructor que crea el kart con todas las propiedades
     * @param sId String identificador del kart
     * @param sNombre String nombre del kart
     * @param iVelocidad int velocidad del kart
     * @param iVelocidadMaxima int velocidad maxima del kart
     */
    public Kart(String sId, String sNombre, int iVelocidad, int iVelocidadMaxima) {
        if (sId == null || sId.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = sId.trim().toUpperCase();
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = sNombre.trim().toUpperCase();
        if (iVelocidadMaxima < 0) {
            throw new IllegalArgumentException();
        }
        this.velocidadMaxima = iVelocidadMaxima;
        if (iVelocidad < 0 || iVelocidad > iVelocidadMaxima) {
            throw new IllegalArgumentException();
        }
        this.velocidad = iVelocidad;
    }

    public void acelerar(int incremento) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Kart otroKart = (Kart) otro;
        if (id.equals(otroKart.id)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        // TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }

    @Override
    public String toString() {
        // TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }
}
