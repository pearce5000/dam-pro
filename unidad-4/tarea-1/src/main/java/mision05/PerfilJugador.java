package mision05;

/**
 * Representa el perfil de un jugador del videojuego.
 * @author Daniel Morales
 * @version 1.0.1
 */
public class PerfilJugador {
    // TODO: Declara los atributos según el README.
    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().

    private String nombre;
    private int nivel;
    private int experiencia;

    public PerfilJugador () {}

    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
        nivel = 1;
        experiencia = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public void ganarExperiencia(int cantidad) {
        if (cantidad < 1) {
            System.out.println("XP inválida");
            return;
        }
        setExperiencia(getExperiencia()+cantidad);
    }

    public void subirNivel() {
        if (experiencia < 100) {
            System.out.println("No se puede subir de nivel");
        }
        if (experiencia >= 100) {
            System.out.println("¡Has subido de nivel!");
            experiencia -= 100;
            nivel++;
        }
    }

    public void mostrarPerfil() {
        System.out.println(nombre+" | Nivel: "+nivel+" | XP: "+experiencia);
    }

    @Override
    public String toString() {
        return getNombre()+" | Nivel: "+getNivel()+" | XP: "+getExperiencia();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        PerfilJugador perfilJugador = (PerfilJugador) object;

        if (this.nombre.equals(perfilJugador.getNombre())) {
            return false;
        }

        return true;
    }
}
