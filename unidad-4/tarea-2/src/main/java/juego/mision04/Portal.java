package juego.mision04;

import java.time.LocalDateTime;

/**
 * Clase que gestiona el cierre de los portales
 * @author Daniel Morales
 * @version 1.0.0
 */
public final class Portal {
    private Portal() {
    }

    /**
     * Funcion que determina si el portal esta cerrado
     * @param llegada LocalDateTime hora de llegada
     * @param inicioIncursion LocalDateTime hora del inicio de la incursion
     * @return true/false
     */
    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if (llegada == null || inicioIncursion == null) {
            throw new IllegalArgumentException();
        }
        if (llegada.isAfter(inicioIncursion)) {
            throw new IllegalArgumentException();
        }
        if (inicioIncursion.isAfter(llegada.plusHours(12))) {
            return false;
        }
        return true;
    }

}
