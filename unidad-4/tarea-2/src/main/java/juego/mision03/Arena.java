package juego.mision03;

/**
 * Clase que selecciona los rivales
 * @author Daniel Morales
 * @version 1.0.0
 */
public final class Arena {

    /**
     * Constructor por defecto de la clase
     */
    private Arena() {}

    /**
     * Funcion que cuenta la cantidad de rivales dentro de un rango
     * @param niveles String que guarda los niveles de los rivales
     * @param nivelMinimo int nivel minimo del rango de rivales
     * @param nivelMaximo int nivel maximo del rango de rivales
     * @return int cantidad de rivales
     */
    public static int contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo) {
        if (niveles == null || niveles.isEmpty() || nivelMinimo > nivelMaximo) {
            throw new IllegalArgumentException();
        }
        niveles = niveles.trim();
        String[] arrayNiveles = niveles.split(",");
        int rivales = 0;
        for (int i = 0; i < arrayNiveles.length; i++) {
            if (arrayNiveles[i] == null || arrayNiveles[i].isBlank()) {
                throw new IllegalArgumentException();
            }
            int valor = Integer.parseInt(arrayNiveles[i]);
            if (valor >= nivelMinimo && valor <= nivelMaximo) {
                rivales++;
            }
        }
        return rivales;
    }

}
