package ies.puerto.es.mision5;


public final class CronometroCarrera {
    private final String id;
    private int vueltas;
    private int mejorTiempo;

    public CronometroCarrera() {
        id = ""+hashCode();
        this.vueltas = 0;
        this.mejorTiempo = 0;
    }

    public CronometroCarrera(String id) {
        this(id, 0, 0);
    }

    public CronometroCarrera(String id, int vueltas, int mejorTiempo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (vueltas < 0) {
            throw new IllegalArgumentException();
        }
        this.vueltas = vueltas;
        if (mejorTiempo < 0) {
            throw new IllegalArgumentException();
        }
        this.mejorTiempo = mejorTiempo;
    }

    public void registrarVuelta(int segundos) {
        if (segundos < 0) {
            throw new IllegalArgumentException();
        }
        if (mejorTiempo > segundos) {
            mejorTiempo = segundos;
        }
        vueltas++;
    }

    public int getVueltas() {
        return vueltas;
    }

    public int getMejorTiempo() {
        return mejorTiempo;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        CronometroCarrera otroCronometro = (CronometroCarrera) otro;
        if (id.equals(otroCronometro.id)) {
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
        return id+" | Vueltas: "+vueltas+" | Mejor tiempo: "+mejorTiempo;
    }
}
