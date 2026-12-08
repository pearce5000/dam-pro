package ies.puerto.es.mision9;


public final class MarcadorArcade {
    private final String id;
    private int puntos;

    public MarcadorArcade() {
        id = ""+hashCode();
        this.puntos = 0;
    }

    public MarcadorArcade(String id) {
        this(id, 0);
    }

    public MarcadorArcade(String id, int puntos) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (puntos < 0) {
            throw new IllegalArgumentException();
        }
        this.puntos = puntos;
    }

    public static int calcularPremio(int gemas, int segundosRestantes) {
        if (gemas < 0 || segundosRestantes < 0) {
            throw new IllegalArgumentException();
        }
        int premio = 0;
        premio += gemas*10;
        premio += segundosRestantes*2;
        return premio;
    }

    public void sumarPuntos(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        puntos += cantidad;
    }

    public int getPuntos() {
        return puntos;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        MarcadorArcade otroMarcador = (MarcadorArcade) otro;
        if (id.equals(otroMarcador.id)) {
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
        return id+" | Puntos: "+puntos;
    }
}
