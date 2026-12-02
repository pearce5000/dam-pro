package juego.mision05;

public class Familiar {
    // TODO: Declara los atributos indicados en el enunciado.
    private final String nombre;
    private String especie;

    public Familiar() {
        this.nombre = "";
    }

    public Familiar(String nombre, String especie) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void mostrarFicha() {
        System.out.println(getNombre()+" | especie: "+getEspecie());
    }

    // TODO: Sobrescribe toString(), equals(Object) y hashCode().

    @Override
    public String toString() {
        return getNombre()+" | especie: "+getEspecie();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Familiar familiar = (Familiar) object;

        if (this.nombre.equals(familiar.getNombre())
                || this.especie.equals(familiar.getEspecie())) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
