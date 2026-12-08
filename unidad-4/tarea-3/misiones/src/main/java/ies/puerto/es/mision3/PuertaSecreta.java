package ies.puerto.es.mision3;


public final class PuertaSecreta {
    private final String id;
    private final String codigo;
    private boolean abierta;

    public PuertaSecreta() {
        id = ""+hashCode();
        codigo = "0000";
        this.abierta = false;
    }

    public PuertaSecreta(String id) {
        this(id, "0000", false);
    }

    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    public PuertaSecreta(String id, String codigo, boolean abierta) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo;
        this.abierta = abierta;
    }

    public boolean intentarAbrir(String intento) {
        if (intento.equals(codigo)) {
            return true;
        }
        return false;
    }

    public void cerrar() {
        abierta = false;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        PuertaSecreta otraPuertaSecreta = (PuertaSecreta) otro;
        if (id.equals(otraPuertaSecreta.id)) {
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
        return id+" | Codigo: "+codigo+" | Abierta: "+abierta;
    }
}
