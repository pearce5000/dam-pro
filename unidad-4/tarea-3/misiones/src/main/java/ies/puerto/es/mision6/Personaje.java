package ies.puerto.es.mision6;


public final class Personaje {
    private final String id;
    private final String nombre;
    private int vida;
    private final int vidaMaxima;

    public Personaje() {
        id = ""+hashCode();
        nombre = "Personaje";
        this.vida = 100;
        vidaMaxima = 100;
    }

    public Personaje(String id) {
        this(id, "Personaje", 100, 100);
    }

    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id;
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        if (vida > vidaMaxima || vida < 0) {
            throw new IllegalArgumentException();
        }
        this.vida = vida;
        this.vidaMaxima = vidaMaxima;
    }

    public void recibirDanio(int puntos) {
        vida = getVida() - puntos;
    }

    public boolean curar(int puntos) {
        if (getVida() == 0) {
            return false;
        }
        vida = getVida() + puntos;
        return true;
    }

    public int getVida() {
        return vida;
    }

    public boolean estaActivo() {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Personaje otroPersonaje = (Personaje) otro;
        if (id.equals(otroPersonaje.id)) {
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
        return id+" | Nombre: "+nombre+" | Vida: "+vida+" | Vida máxima: "+vidaMaxima;
    }
}
