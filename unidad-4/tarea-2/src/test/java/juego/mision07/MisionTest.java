package juego.mision07;

import org.junit.jupiter.api.Test;

import static evaluacion.VerificarJuego.*;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_fichaDelEscudo() {
        assertEquals("Égida | energía: 25", new EscudoRunico("Égida", 25).toString());
    }

    @Test
    void prueba02_bloqueaConEnergiaJusta() {
        EscudoRunico escudo = new EscudoRunico("Égida", 25);
        assertTrue(escudo.bloquear());
        assertEquals(0, campo(escudo, "energia"));
    }

    @Test
    void prueba03_energiaInsuficiente() {
        EscudoRunico escudo = new EscudoRunico("Égida", 24);
        assertFalse(escudo.bloquear());
        assertEquals(24, campo(escudo, "energia"));
    }

    @Test
    void prueba04_variosBloqueos() {
        EscudoRunico escudo = new EscudoRunico("Égida", 50);
        assertTrue(escudo.bloquear());
        assertTrue(escudo.bloquear());
        assertFalse(escudo.bloquear());
    }

    @Test
    void prueba05_recargaHastaElTope() {
        EscudoRunico escudo = new EscudoRunico("Égida", 0);
        assertEquals(40, escudo.recargar());
        assertEquals(80, escudo.recargar());
        assertEquals(100, escudo.recargar());
        assertEquals(100, escudo.recargar());
    }

    @Test
    void prueba06_extremosDeEnergia() {
        assertDoesNotThrow(() -> new EscudoRunico("Égida", 0));
        assertDoesNotThrow(() -> new EscudoRunico("Égida", 100));
        assertThrows(IllegalArgumentException.class, () -> new EscudoRunico("Égida", -1));
        assertThrows(IllegalArgumentException.class, () -> new EscudoRunico("Égida", 101));
    }

    @Test
    void prueba07_nombreObligatorio() {
        assertThrows(IllegalArgumentException.class, () -> new EscudoRunico(null, 25));
        assertThrows(IllegalArgumentException.class, () -> new EscudoRunico(" ", 25));
    }

    @Test
    void prueba08_igualdadPorNombre() {
        identidad(new EscudoRunico("Égida", 0), new EscudoRunico("Égida", 100), new EscudoRunico("Escama", 0));
    }

    @Test
    void prueba09_atributosProtegidos() {
        campoPrivado(EscudoRunico.class, "nombre", true);
        campoPrivado(EscudoRunico.class, "energia", false);
    }

    @Test
    void prueba10_partidaDelEscudo() {
        assertEquals("true\nfalse\n40\n80\n100", salida(() -> Partida.main(new String[0])));
    }
}
