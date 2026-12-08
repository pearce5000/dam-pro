package ies.puerto.es.mision10;


public final class Dron {
    private final String id;
    private final String alias;
    private int sector;
    private static int totalCreados;

    public Dron() {
        id = ""+hashCode();
        alias = "Dron";
        this.sector = 0;
    }

    public Dron(String id) {
        this(id, "Dron", 0);
    }

    public Dron(String id, String alias) {
        this(id, alias, 0);
    }

    public Dron(String id, String alias, int sector) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.alias = alias;
        if (sector < 0) {
            throw new IllegalArgumentException();
        }
        this.sector = sector;
        totalCreados++;
    }

    public void moverA(int sectorDestino) {
        if (sectorDestino < 0) {
            throw new IllegalArgumentException();
        }
        sector = sectorDestino;
    }

    public int getSector() {
        return sector;
    }

    public static int getTotalCreados() {
        return totalCreados;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Dron otroDron = (Dron) otro;
        if (id.equals(otroDron.id)) {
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
        return id+" | Alias: "+alias+" | Sector: "+sector+" | Total creados: "+totalCreados;
    }
}
