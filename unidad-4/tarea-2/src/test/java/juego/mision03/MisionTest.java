package juego.mision03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_signosYEspacios() {
        assertEquals(3, Arena.contarRivalesEnRango(" -2, +3, 5, 9 ", -2, 5));
    }

    @Test
    void prueba02_incluyeAmbosLimites() {
        assertEquals(2, Arena.contarRivalesEnRango("-1,0,10,11", 0, 10));
    }

    @Test
    void prueba03_rangoDeUnNivel() {
        assertEquals(2, Arena.contarRivalesEnRango("4,5,4", 4, 4));
    }

    @Test
    void prueba04_extremosDelTipoInt() {
        assertEquals(2, Arena.contarRivalesEnRango("-2147483648,2147483647", Integer.MIN_VALUE, Integer.MAX_VALUE));
    }

    @Test
    void prueba05_sinRivalesEnRango() {
        assertEquals(0, Arena.contarRivalesEnRango("8", 0, 7));
    }

    @Test
    void prueba06_tablonNuloOVacio() {
        assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango(null, 0, 5));
        assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango("", 0, 5));
        assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango("  ", 0, 5));
    }

    @Test
    void prueba07_fichaVacia() {
        for (String entrada : new String[]{",1", "1,", "1,,2", "1, ,2"}) {
            assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango(entrada, 0, 5));
        }
    }

    @Test
    void prueba08_fichaNoEntera() {
        for (String entrada : new String[]{"1,2.5", "1,lobo"}) {
            assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango(entrada, 0, 5));
        }
    }

    @Test
    void prueba09_nivelFueraDeInt() {
        for (String entrada : new String[]{"2147483648", "-2147483649"}) {
            assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango(entrada, 0, 5));
        }
    }

    @Test
    void prueba10_rangoInvertido() {
        assertThrows(IllegalArgumentException.class, () -> Arena.contarRivalesEnRango("4", 5, 1));
    }
}
