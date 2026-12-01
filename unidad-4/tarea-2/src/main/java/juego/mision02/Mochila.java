package juego.mision02;

/**
 * Clase que ordena la mochila
 * @author Daniel Morales
 * @version 1.0.0
 */
public final class Mochila {
    private Mochila() {
    }

    /**
     * Funcion que ordena la mochila dejando los objetos malditos al final
     * @param mochila int[] array que contiene los objetos
     * @return int[] mochila ordenada
     */
    public static int[] moverMaldicionesAlFondo(int[] mochila) {
        if (mochila == null) {
            throw new IllegalArgumentException();
        }
        if (mochila.length == 0) {
            return new int[0];
        }
        int[] mochilaOrdenada = new int[mochila.length];
        int posicion = 0;

        for (int i = 0; i < mochila.length; i++) {
            int objeto = mochila[i];
            if (objeto >= 0) {
                mochilaOrdenada[posicion] = objeto;
                posicion++;
            }
        }
        for (int i = 0; i < mochila.length || posicion < mochila.length; i++) {
            int objetoMaldito = mochila[i];
            if (objetoMaldito < 0) {
                mochilaOrdenada[posicion] = objetoMaldito;
                posicion++;
            }
        }

        return mochilaOrdenada;
    }
}
