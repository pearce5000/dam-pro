package juego.mision06;

import org.junit.jupiter.api.Test;

import static evaluacion.VerificarJuego.*;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_bolsaVaciaAlComenzar() {
        assertEquals("Luna | capacidad: 10 | gemas: 0", new BolsaGemas("Luna", 10).toString());
    }

    @Test
    void prueba02_guardaHastaElLimite() {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        assertTrue(bolsa.guardar(10));
        assertEquals(10, campo(bolsa, "gemas"));
    }

    @Test
    void prueba03_rechazaExcesoYDesbordamiento() {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        assertTrue(bolsa.guardar(8));
        assertFalse(bolsa.guardar(3));
        assertFalse(bolsa.guardar(Integer.MAX_VALUE));
        assertEquals(8, campo(bolsa, "gemas"));
    }

    @Test
    void prueba04_retiraTodasLasGemas() {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        assertTrue(bolsa.guardar(8));
        assertTrue(bolsa.retirar(8));
        assertEquals(0, campo(bolsa, "gemas"));
    }

    @Test
    void prueba05_rechazaRetiradaSinSaldo() {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        assertFalse(bolsa.retirar(1));
        assertEquals(0, campo(bolsa, "gemas"));
    }

    @Test
    void prueba06_rechazaCantidadesNoPositivas() {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        assertFalse(bolsa.guardar(0));
        assertFalse(bolsa.guardar(-1));
        assertFalse(bolsa.retirar(0));
        assertFalse(bolsa.retirar(-1));
        assertEquals(0, campo(bolsa, "gemas"));
    }

    @Test
    void prueba07_validaElConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new BolsaGemas(null, 10));
        assertThrows(IllegalArgumentException.class, () -> new BolsaGemas(" ", 10));
        assertThrows(IllegalArgumentException.class, () -> new BolsaGemas("Luna", 0));
        assertThrows(IllegalArgumentException.class, () -> new BolsaGemas("Luna", -1));
    }

    @Test
    void prueba08_igualdadPorPropietario() {
        BolsaGemas llena = new BolsaGemas("Luna", 10);
        llena.guardar(8);
        identidad(llena, new BolsaGemas("Luna", 12), new BolsaGemas("Sol", 10));
    }

    @Test
    void prueba09_atributosProtegidos() {
        campoPrivado(BolsaGemas.class, "propietario", true);
        campoPrivado(BolsaGemas.class, "capacidad", false);
        campoPrivado(BolsaGemas.class, "gemas", false);
    }

    @Test
    void prueba10_partidaDelInventario() {
        assertEquals("true\nfalse\ntrue\nLuna | capacidad: 10 | gemas: 0", salida(() -> Partida.main(new String[0])));
    }
}
