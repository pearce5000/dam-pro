package ies.puerto.es.mision0;

/**
 * Modelo de Mando.
 * @author Profesor
 * @version 1.0
 */
public class Mando {
    private final String identificador;
    private String modelo;
    private final Pila pila;

    /**
     * Crea un objeto con identificador nuevo y valores por defecto.
     */
    public Mando() {
        this(java.util.UUID.randomUUID().toString());
    }

    /**
     * Crea un objeto con valores por defecto.
     * @param identificador identificador del objeto
     * @throws IllegalArgumentException si identificador no es válido
     */
    public Mando(String identificador) {
        this(identificador, "Arcade", new Pila());
    }

    /**
     * Construye y valida el estado inicial.
     * @param identificador identificador del objeto
     * @param modelo modelo del objeto
     * @param pila pila del objeto
     * @throws IllegalArgumentException si los valores no son válidos
     */
    public Mando(String identificador, String modelo, Pila pila) {
        texto(identificador); texto(modelo); java.util.Objects.requireNonNull(pila);  this.identificador = identificador; this.modelo = modelo; this.pila = pila; 
    }

    /**
     * Obtiene identificador.
     * @return identificador
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene modelo.
     * @return modelo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Obtiene pila.
     * @return pila
     */
    public Pila getPila() {
        return pila;
    }

    /**
     * Modifica modelo.
     * @param modelo modelo del objeto
     * @throws IllegalArgumentException si el texto no es válido
     */
    public void setModelo(String modelo) {
        texto(modelo);this.modelo = modelo;
    }

    /**
     * Consume una unidad mediante la pila.
     * @return resultado de la operación
     */
    public boolean pulsarBoton() {
        return pila.consumir(1);
    }

    /**
     * Delega en la pila.
     * @param cantidad cantidad del objeto
     * @throws IllegalArgumentException si la cantidad no es válida
     */
    public void recargar(int cantidad) {
        pila.recargar(cantidad);
    }

    private static void texto(String texto) { if (texto == null || texto.isBlank()) throw new IllegalArgumentException(); }
    private static void positivo(int cantidad) { if (cantidad <= 0) throw new IllegalArgumentException(); }

    /**
     * Compara identificadores del mismo tipo.
     * @param otro otro del objeto
     * @return si son iguales
     */
    public boolean equals(Object otro) {
        return this==otro || (otro!=null && getClass()==otro.getClass() && identificador.equals(((Mando)otro).identificador));
    }

    /**
     * Calcula el hash del identificador.
     * @return código hash
     */
    public int hashCode() {
        return identificador.hashCode();
    }

    /**
     * Describe el identificador y el estado.
     * @return representación textual
     */
    public String toString() {
        return "Mando{identificador="+identificador+", modelo="+modelo+", pila="+pila+"}";
    }
}
