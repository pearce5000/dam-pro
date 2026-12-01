package juego.mision10;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static evaluacion.VerificarJuego.*;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {
    private static final LocalDateTime INICIO = LocalDateTime.of(2026, 7, 2, 20, 0);

    @Test
    void prueba01_fichaDeInscripcionActiva() {
        assertEquals("RAID-1 | inicio: 2026-07-02T20:00 | retirada: false",
            new InscripcionIncursion("RAID-1", INICIO).toString());
    }

    @Test
    void prueba02_permiteVeinticuatroHoras() {
        assertTrue(InscripcionIncursion.puedeRetirarse(INICIO.minusHours(24), INICIO));
        assertTrue(InscripcionIncursion.puedeRetirarse(INICIO.minusDays(2), INICIO));
    }

    @Test
    void prueba03_rechazaFaltaDeAntelacion() {
        assertFalse(InscripcionIncursion.puedeRetirarse(INICIO.minusHours(24).plusNanos(1), INICIO));
        assertFalse(InscripcionIncursion.puedeRetirarse(INICIO, INICIO));
    }

    @Test
    void prueba04_validaElPlazo() {
        assertThrows(IllegalArgumentException.class, () -> InscripcionIncursion.puedeRetirarse(null, INICIO));
        assertThrows(IllegalArgumentException.class, () -> InscripcionIncursion.puedeRetirarse(INICIO, null));
        assertThrows(IllegalArgumentException.class, () -> InscripcionIncursion.puedeRetirarse(INICIO.plusNanos(1), INICIO));
    }

    @Test
    void prueba05_validaLaInscripcion() {
        assertThrows(IllegalArgumentException.class, () -> new InscripcionIncursion(null, INICIO));
        assertThrows(IllegalArgumentException.class, () -> new InscripcionIncursion(" ", INICIO));
        assertThrows(IllegalArgumentException.class, () -> new InscripcionIncursion("RAID-1", null));
    }

    @Test
    void prueba06_conservaPlazaConPlazoInsuficiente() {
        InscripcionIncursion plaza = new InscripcionIncursion("RAID-1", INICIO);
        assertFalse(plaza.retirarse(INICIO.minusHours(23).minusMinutes(59)));
        assertEquals(false, campo(plaza, "retirada"));
    }

    @Test
    void prueba07_retiraLaPlazaUnaSolaVez() {
        InscripcionIncursion plaza = new InscripcionIncursion("RAID-1", INICIO);
        assertTrue(plaza.retirarse(INICIO.minusHours(24)));
        assertFalse(plaza.retirarse(INICIO.minusHours(24)));
        assertEquals(true, campo(plaza, "retirada"));
    }

    @Test
    void prueba08_validaAunqueYaEsteRetirada() {
        InscripcionIncursion plaza = new InscripcionIncursion("RAID-1", INICIO);
        assertTrue(plaza.retirarse(INICIO.minusHours(24)));
        assertThrows(IllegalArgumentException.class, () -> plaza.retirarse(null));
        assertThrows(IllegalArgumentException.class, () -> plaza.retirarse(INICIO.plusNanos(1)));
    }

    @Test
    void prueba09_identidadPorCodigo() {
        InscripcionIncursion retirada = new InscripcionIncursion("RAID-1", INICIO);
        retirada.retirarse(INICIO.minusHours(24));
        identidad(retirada, new InscripcionIncursion("RAID-1", INICIO.plusDays(1)), new InscripcionIncursion("RAID-2", INICIO));
        campoPrivado(InscripcionIncursion.class, "codigo", true);
        campoPrivado(InscripcionIncursion.class, "inicio", false);
        campoPrivado(InscripcionIncursion.class, "retirada", false);
    }

    @Test
    void prueba10_partidaDeLaIncursion() {
        assertEquals("false\ntrue\nfalse", salida(() -> Partida.main(new String[0])));
    }
}
