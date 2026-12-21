package ies.puerto.es.mision0;

/**
 * Modelo de Pila.
 * @author Profesor
 * @version 1.0
 */
public class Pila {
    /** Capacidad inicial predeterminada. */
    public static final int CAPACIDAD_DEFECTO = 10;
    private final String identificador;
    private final int capacidad;
    private int energia;

    /**
     * Crea un objeto con identificador nuevo y valores por defecto.
     */
    public Pila() {
        this(java.util.UUID.randomUUID().toString());
    }

    /**
     * Crea un objeto con valores por defecto.
     * @param identificador identificador del objeto
     * @throws IllegalArgumentException si identificador no es válido
     */
    public Pila(String identificador) {
        this(identificador, CAPACIDAD_DEFECTO, CAPACIDAD_DEFECTO);
    }

    /**
     * Construye y valida el estado inicial.
     * @param identificador identificador del objeto
     * @param capacidad capacidad del objeto
     * @param energia energia del objeto
     * @throws IllegalArgumentException si los valores no son válidos
     */
    public Pila(String identificador, int capacidad, int energia) {
        texto(identificador); if(capacidad<=0 || energia<0 || energia>capacidad)throw new IllegalArgumentException(); this.identificador = identificador; this.capacidad = capacidad; this.energia = energia;
    }

    /**
     * Obtiene identificador.
     * @return identificador
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Obtiene capacidad.
     * @return capacidad
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Obtiene energia.
     * @return energia
     */
    public int getEnergia() {
        return energia;
    }

    /**
     * Cantidad positiva; si no alcanza devuelve false sin cambios.
     * @param cantidad cantidad del objeto
     * @return resultado de la operación
     * @throws IllegalArgumentException si la cantidad no es válida
     */
    public boolean consumir(int cantidad) {
        positivo(cantidad); if(energia<cantidad)return false; energia-=cantidad; return true;
    }

    /**
     * Cantidad positiva; limita a la capacidad.
     * @param cantidad cantidad del objeto
     * @throws IllegalArgumentException si la cantidad no es válida
     */
    public void recargar(int cantidad) {
        positivo(cantidad); energia+=Math.min(cantidad, capacidad-energia);
    }

    private static void texto(String texto) {
        if (texto == null || texto.isBlank()) throw new IllegalArgumentException();
    }
    private static void positivo(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException();
    }

    /**
     * Compara identificadores del mismo tipo.
     * @param otro otro del objeto
     * @return si son iguales
     */
    public boolean equals(Object otro) {
        return this==otro || (otro!=null && getClass()==otro.getClass() && identificador.equals(((Pila)otro).identificador));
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
        return "Pila{identificador="+identificador+", capacidad="+capacidad+", energia="+energia+"}";
    }
}
