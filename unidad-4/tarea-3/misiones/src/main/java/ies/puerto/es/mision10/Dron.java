package ies.puerto.es.mision10;


public final class Dron {
    private final String id;
    private final String alias;
    private int sector;
    private static int totalCreados;

    public Dron() {
        // TODO: Generar un id y delegar en el constructor con id
        throw new UnsupportedOperationException("Pendiente: Generar un id y delegar en el constructor con id");
    }

    public Dron(String id) {
        // TODO: Delegar en el constructor completo con los valores iniciales
        throw new UnsupportedOperationException("Pendiente: Delegar en el constructor completo con los valores iniciales");
    }

    public Dron(String id, String alias) {
        this(id, alias, 0);
    }

    public Dron(String id, String alias, int sector) {
        // TODO: Validar y asignar todos los campos. Incrementar el contador una vez
        throw new UnsupportedOperationException("Pendiente: Validar y asignar todos los campos. Incrementar el contador una vez");
    }

    public void moverA(int sectorDestino) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public int getSector() {
        return sector;
    }

    public static int getTotalCreados() {
        return totalCreados;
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
