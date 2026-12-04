package ies.puerto.es.mision8;


public final class SalaMultijugador {
    private final String id;
    private final String codigo;
    private boolean ocupada;

    public SalaMultijugador() {
        // TODO: Generar un id y delegar en el constructor con id
        throw new UnsupportedOperationException("Pendiente: Generar un id y delegar en el constructor con id");
    }

    public SalaMultijugador(String id) {
        // TODO: Delegar en el constructor completo con los valores iniciales
        throw new UnsupportedOperationException("Pendiente: Delegar en el constructor completo con los valores iniciales");
    }

    public SalaMultijugador(String id, String codigo) {
        this(id, codigo, false);
    }

    public SalaMultijugador(String id, String codigo, boolean ocupada) {
        // TODO: Validar y asignar todos los campos
        throw new UnsupportedOperationException("Pendiente: Validar y asignar todos los campos");
    }

    public static boolean esCodigoValido(String codigo) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public boolean entrar(String intento) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public boolean estaOcupada() {
        return ocupada;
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
