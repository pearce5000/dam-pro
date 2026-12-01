package juego.mision04;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {
    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 7, 2, 20, 0);

    @Test
    void prueba01_umbralExacto() {
        assertFalse(Portal.portalCerrado(INICIO.minusHours(12), INICIO));
    }

    @Test
    void prueba02_unNanosegundoDespuesDelUmbral() {
        assertTrue(Portal.portalCerrado(INICIO.minusHours(12).plusNanos(1), INICIO));
    }

    @Test
    void prueba03_unNanosegundoAntesDelUmbral() {
        assertFalse(Portal.portalCerrado(INICIO.minusHours(12).minusNanos(1), INICIO));
    }

    @Test
    void prueba04_antelacionAmplia() {
        assertFalse(Portal.portalCerrado(INICIO.minusDays(2), INICIO));
    }

    @Test
    void prueba05_antelacionCorta() {
        assertTrue(Portal.portalCerrado(INICIO.minusMinutes(15), INICIO));
    }

    @Test
    void prueba06_llegadaAlInicio() {
        assertTrue(Portal.portalCerrado(INICIO, INICIO));
    }

    @Test
    void prueba07_cruceDeAnio() {
        assertTrue(Portal.portalCerrado(LocalDateTime.of(2026, 12, 31, 23, 0), LocalDateTime.of(2027, 1, 1, 1, 0)));
    }

    @Test
    void prueba08_llegadaPosterior() {
        assertThrows(IllegalArgumentException.class, () -> Portal.portalCerrado(INICIO.plusNanos(1), INICIO));
    }

    @Test
    void prueba09_llegadaNula() {
        assertThrows(IllegalArgumentException.class, () -> Portal.portalCerrado(null, INICIO));
    }

    @Test
    void prueba10_inicioNulo() {
        assertThrows(IllegalArgumentException.class, () -> Portal.portalCerrado(INICIO, null));
    }
}
