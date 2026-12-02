package juego.mision05;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        // TODO: Ejecuta las acciones del enunciado y muestra los resultados.
        System.out.println("Misión 05 preparada");

        Familiar familiar = new Familiar("Luna", "cuervo");
        familiar.mostrarFicha();
        Familiar familiar1 = new Familiar("Luna", "zorro");
        System.out.println(familiar.equals(familiar1));
    }
}
