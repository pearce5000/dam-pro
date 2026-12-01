package juego.mision02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_agrupaMaldiciones() {
        assertArrayEquals(new int[]{4, 0, 4, -2, -1}, Mochila.moverMaldicionesAlFondo(new int[]{-2, 4, -1, 0, 4}));
    }

    @Test
    void prueba02_mantieneOrdenDeObjetos() {
        assertArrayEquals(new int[]{7, 0, 3, -1}, Mochila.moverMaldicionesAlFondo(new int[]{7, -1, 0, 3}));
    }

    @Test
    void prueba03_mantieneOrdenDeMaldiciones() {
        assertArrayEquals(new int[]{2, -4, -1, -4}, Mochila.moverMaldicionesAlFondo(new int[]{-4, -1, 2, -4}));
    }

    @Test
    void prueba04_copiaSinMaldiciones() {
        int[] entrada = {3, 0, 2};
        int[] salida = Mochila.moverMaldicionesAlFondo(entrada);
        assertNotSame(entrada, salida);
        assertArrayEquals(entrada, salida);
    }

    @Test
    void prueba05_soloMaldiciones() {
        int[] entrada = {-1, -3};
        int[] salida = Mochila.moverMaldicionesAlFondo(entrada);
        assertNotSame(entrada, salida);
        assertArrayEquals(entrada, salida);
    }

    @Test
    void prueba06_huecoLibre() {
        assertArrayEquals(new int[]{0}, Mochila.moverMaldicionesAlFondo(new int[]{0}));
    }

    @Test
    void prueba07_mochilaVacia() {
        int[] entrada = {};
        int[] salida = Mochila.moverMaldicionesAlFondo(entrada);
        assertNotSame(entrada, salida);
        assertArrayEquals(new int[0], salida);
    }

    @Test
    void prueba08_mochilaNula() {
        assertThrows(IllegalArgumentException.class, () -> Mochila.moverMaldicionesAlFondo(null));
    }

    @Test
    void prueba09_noModificaLaMochila() {
        int[] entrada = {-1, 2, -4};
        Mochila.moverMaldicionesAlFondo(entrada);
        assertArrayEquals(new int[]{-1, 2, -4}, entrada);
    }

    @Test
    void prueba10_laCopiaEsIndependiente() {
        int[] entrada = {-1, 3};
        int[] salida = Mochila.moverMaldicionesAlFondo(entrada);
        salida[0] = 50;
        assertArrayEquals(new int[]{-1, 3}, entrada);
    }
}
