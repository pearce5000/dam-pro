package ies.puerto.es.mision3;


public final class PuertaSecreta {
    private final String id;
    private final String codigo;
    private boolean abierta;

    public PuertaSecreta() {
        // TODO: Generar un id y delegar en el constructor con id
        throw new UnsupportedOperationException("Pendiente: Generar un id y delegar en el constructor con id");
    }

    public PuertaSecreta(String id) {
        // TODO: Delegar en el constructor completo con los valores iniciales
        throw new UnsupportedOperationException("Pendiente: Delegar en el constructor completo con los valores iniciales");
    }

    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    public PuertaSecreta(String id, String codigo, boolean abierta) {
        // TODO: Validar y asignar todos los campos
        throw new UnsupportedOperationException("Pendiente: Validar y asignar todos los campos");
    }

    public boolean intentarAbrir(String intento) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public void cerrar() {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public boolean estaAbierta() {
        return abierta;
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
