package ies.puerto.es.mision6;


public final class Personaje {
    private final String id;
    private final String nombre;
    private int vida;
    private final int vidaMaxima;

    public Personaje() {
        // TODO: Generar un id y delegar en el constructor con id
        throw new UnsupportedOperationException("Pendiente: Generar un id y delegar en el constructor con id");
    }

    public Personaje(String id) {
        // TODO: Delegar en el constructor completo con los valores iniciales
        throw new UnsupportedOperationException("Pendiente: Delegar en el constructor completo con los valores iniciales");
    }

    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        // TODO: Validar y asignar todos los campos
        throw new UnsupportedOperationException("Pendiente: Validar y asignar todos los campos");
    }

    public void recibirDanio(int puntos) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public boolean curar(int puntos) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public int getVida() {
        return vida;
    }

    public boolean estaActivo() {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    @Override
    public boolean equals(Object otro) {
        // TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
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
