package ies.puerto.es.mision4;


public final class RobotExplorador {
    private final String id;
    private int energia;
    private final int energiaMaxima;

    public RobotExplorador() {
        id = ""+hashCode();
        this.energia = 0;
        energiaMaxima = 10;
    }

    public RobotExplorador(String id) {
        this(id, 0, 10);
    }

    public RobotExplorador(String id, int energiaMaxima) {
        this(id, energiaMaxima, energiaMaxima);
    }

    public RobotExplorador(String id, int energia, int energiaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (energia > energiaMaxima || energia < 0) {
            throw new IllegalArgumentException();
        }
        this.energia = energia;
        this.energiaMaxima = energiaMaxima;
    }

    public boolean consumirEnergia(int cantidad) {
        if (cantidad > getEnergia()) {
            return false;
        }
        return true;
    }

    public void recargar(int cantidad) {
        energia = getEnergia()+cantidad;
        if (energia > energiaMaxima) {
            energia = energiaMaxima;
        }
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        RobotExplorador otroRobotExplorador = (RobotExplorador) otro;
        if (id.equals(otroRobotExplorador.id)) {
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
        return id+" | Energía: "+energia+" | Energía máxima: "+energiaMaxima;
    }
}
