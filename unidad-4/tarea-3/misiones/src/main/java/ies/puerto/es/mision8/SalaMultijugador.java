package ies.puerto.es.mision8;


public final class SalaMultijugador {
    private final String id;
    private final String codigo;
    private boolean ocupada;

    public SalaMultijugador() {
        id = ""+hashCode();
        codigo = "ABC123";
        this.ocupada = false;
    }

    public SalaMultijugador(String id) {
        this(id, "ABC123", false);
    }

    public SalaMultijugador(String id, String codigo) {
        this(id, codigo, false);
    }

    public SalaMultijugador(String id, String codigo, boolean ocupada) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo;
        this.ocupada = ocupada;
    }

    public static boolean esCodigoValido(String codigo) {
        if (codigo == null || codigo.length() != 6) {
            return false;
        }
        return true;
    }

    public boolean entrar(String intento) {
        if (intento.equals(codigo)) {
            return true;
        }
        return false;
    }

    public boolean estaOcupada() {
        return ocupada;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        SalaMultijugador otraSala = (SalaMultijugador) otro;
        if (id.equals(otraSala.id)) {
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
        return id+" | Codigo: "+codigo+" | Ocupada: "+ocupada;
    }
}
