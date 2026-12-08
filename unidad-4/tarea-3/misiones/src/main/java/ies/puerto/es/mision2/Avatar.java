package ies.puerto.es.mision2;


public final class Avatar {
    private final String id;
    private final String nombre;
    private int x;
    private int y;

    public Avatar() {
        id = "AVATAR-"+hashCode();
        nombre = "Avatar";
        this.x = 0;
        this.y= 0;
    }

    public Avatar(String id) {
        this (id, "Avatar", 0, 0);
    }

    public Avatar(String id, String nombre, int x, int y) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim().toUpperCase();
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre.trim().toUpperCase();
        this.x = x;
        this.y = y;
    }

    public void mover(int desplazamientoX, int desplazamientoY) {
        x += desplazamientoX;
        y += desplazamientoY;
    }

    public boolean comparteCasillaCon(Avatar otro) {
        if (x == otro.x && y == otro.y) {
            return true;
        }
        return false;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Avatar otroAvatar = (Avatar) otro;
        if (id.equals(otroAvatar.id)) {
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
        return id+" | Nombre: "+nombre+" | X: "+x+" | Y: "+y;
    }
}
