package juego.mision08;

import org.junit.jupiter.api.Test;

import static evaluacion.VerificarJuego.*;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_cofreSelladoAlComenzar() {
        assertEquals("LUX | recompensa: 75 | abierto: false", new CofreJefe("LUX", 75).toString());
    }

    @Test
    void prueba02_entregaElBotinAlAbrir() {
        CofreJefe cofre = new CofreJefe("LUX", 75);
        assertEquals(75, cofre.abrir());
        assertEquals(true, campo(cofre, "abierto"));
    }

    @Test
    void prueba03_soloUnaRecompensa() {
        CofreJefe cofre = new CofreJefe("LUX", 75);
        assertEquals(75, cofre.abrir());
        assertEquals(0, cofre.abrir());
        assertEquals(0, cofre.abrir());
    }

    @Test
    void prueba04_guardaElValorOriginal() {
        CofreJefe cofre = new CofreJefe("LUX", 75);
        cofre.abrir();
        assertEquals(75, campo(cofre, "recompensa"));
    }

    @Test
    void prueba05_fichaDelCofreAbierto() {
        CofreJefe cofre = new CofreJefe("LUX", 75);
        cofre.abrir();
        assertEquals("LUX | recompensa: 75 | abierto: true", cofre.toString());
    }

    @Test
    void prueba06_validaLaRuna() {
        assertThrows(IllegalArgumentException.class, () -> new CofreJefe(null, 75));
        assertThrows(IllegalArgumentException.class, () -> new CofreJefe(" ", 75));
    }

    @Test
    void prueba07_validaLaRecompensa() {
        assertThrows(IllegalArgumentException.class, () -> new CofreJefe("LUX", 0));
        assertThrows(IllegalArgumentException.class, () -> new CofreJefe("LUX", -1));
    }

    @Test
    void prueba08_igualdadPorRuna() {
        CofreJefe abierto = new CofreJefe("LUX", 75);
        abierto.abrir();
        identidad(abierto, new CofreJefe("LUX", 80), new CofreJefe("NOX", 75));
    }

    @Test
    void prueba09_atributosProtegidos() {
        campoPrivado(CofreJefe.class, "runa", true);
        campoPrivado(CofreJefe.class, "recompensa", false);
        campoPrivado(CofreJefe.class, "abierto", false);
    }

    @Test
    void prueba10_partidaDelCofre() {
        assertEquals("75\n0\n0\nIguales: true", salida(() -> Partida.main(new String[0])));
    }
}
