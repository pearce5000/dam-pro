package juego.mision01;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_sumaSelectiva() {
        assertEquals(21L, Botin.sumarBotinDeElite(new int[]{4, 9, 4, 12}, 4));
    }

    @Test
    void prueba02_excluyeUmbral() {
        assertEquals(0L, Botin.sumarBotinDeElite(new int[]{4, 4}, 4));
    }

    @Test
    void prueba03_noHayBotinDeElite() {
        assertEquals(0L, Botin.sumarBotinDeElite(new int[]{1, 2}, 10));
    }

    @Test
    void prueba04_sumaTodasLasPiezas() {
        assertEquals(6L, Botin.sumarBotinDeElite(new int[]{1, 2, 3}, 0));
    }

    @Test
    void prueba05_admiteUmbralNegativo() {
        assertEquals(-2L, Botin.sumarBotinDeElite(new int[]{-8, -3, 0, 1}, -4));
    }

    @Test
    void prueba06_inventarioVacio() {
        assertEquals(0L, Botin.sumarBotinDeElite(new int[0], 4));
    }

    @Test
    void prueba07_inventarioNulo() {
        assertThrows(IllegalArgumentException.class, () -> Botin.sumarBotinDeElite(null, 4));
    }

    @Test
    void prueba08_evitaDesbordamiento() {
        assertEquals(4294967294L, Botin.sumarBotinDeElite(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 0));
    }

    @Test
    void prueba09_umbralMaximo() {
        assertEquals(0L, Botin.sumarBotinDeElite(new int[]{Integer.MAX_VALUE}, Integer.MAX_VALUE));
    }

    @Test
    void prueba10_conservaInventario() {
        int[] entrada = {4, 9, 3};
        Botin.sumarBotinDeElite(entrada, 4);
        assertArrayEquals(new int[]{4, 9, 3}, entrada);
    }
}
