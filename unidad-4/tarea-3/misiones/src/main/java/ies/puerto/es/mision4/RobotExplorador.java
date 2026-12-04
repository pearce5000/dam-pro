package ies.puerto.es.mision4;


public final class RobotExplorador {
    private final String id;
    private int energia;
    private final int energiaMaxima;

    public RobotExplorador() {
        // TODO: Generar un id y delegar en el constructor con id
        throw new UnsupportedOperationException("Pendiente: Generar un id y delegar en el constructor con id");
    }

    public RobotExplorador(String id) {
        // TODO: Delegar en el constructor completo con los valores iniciales
        throw new UnsupportedOperationException("Pendiente: Delegar en el constructor completo con los valores iniciales");
    }

    public RobotExplorador(String id, int energiaMaxima) {
        this(id, energiaMaxima, energiaMaxima);
    }

    public RobotExplorador(String id, int energia, int energiaMaxima) {
        // TODO: Validar y asignar todos los campos
        throw new UnsupportedOperationException("Pendiente: Validar y asignar todos los campos");
    }

    public boolean consumirEnergia(int cantidad) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public void recargar(int cantidad) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public int getEnergia() {
        return energia;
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
