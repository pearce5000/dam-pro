package juego.mision01;

/**
 * Clase relacionada con el botin
 * @author Daniel Morales
 * @version 1.0.0
 */
public final class Botin {
    /**
     * Constructor por defecto de la clase
     */
    private Botin() {}

    /**
     * Funcion que suma los valores superiores a un umbral definido
     * @param valoresBotin int[] array de los valores de botin
     * @param umbralRareza int umbral minimo para que un valor se procese
     * @return long suma de los numeros mayores al umbral
     * @exception IllegalArgumentException
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null) {
            throw new IllegalArgumentException();
        }
        if (valoresBotin.length == 0) {
            return 0L;
        }

        long resultado = 0L;
        for (int valor : valoresBotin) {
            if (valor > umbralRareza) {
                resultado += valor;
            }
        }

        return resultado;
    }

}
