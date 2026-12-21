package ies.puerto.es.mision0;

/** Ejemplo resuelto.
 * @author Profesor
 * @version 1.0
 */
public class Mision0 {
    /** Ejecuta el ejemplo.
     * @param args argumentos de consola
     */
    public static void main(String[] args) {
        Pila pila = new Pila("P", 3, 3);
        Mando mando = new Mando("M", "Arcade", pila);
        System.out.println(mando.pulsarBoton());
        System.out.println(pila.getEnergia());
    }
}
