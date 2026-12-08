package ies.puerto.es.mision7;


public final class Monedero {
    private final String id;
    private int saldo;

    public Monedero() {
        id = ""+hashCode();
        this.saldo = 0;
    }

    public Monedero(String id) {
        this(id, 0);
    }

    public Monedero(String id, int saldo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (saldo < 0) {
            throw new IllegalArgumentException();
        }
        this.saldo = saldo;
    }

    public void anadirMonedas(int cantidad) {
        if (cantidad < 1) {
            throw new IllegalArgumentException();
        }
        saldo += cantidad;
    }

    public boolean gastar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > getSaldo()) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }

    public int getSaldo() {
        return saldo;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Monedero otroMonedero = (Monedero) otro;
        if (id.equals(otroMonedero.id)) {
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
        return id+" | Saldo: "+saldo;
    }
}
