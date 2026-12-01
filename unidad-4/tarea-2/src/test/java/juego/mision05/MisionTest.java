package juego.mision05;

import org.junit.jupiter.api.Test;

import static evaluacion.VerificarJuego.*;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {

    @Test
    void prueba01_fichaContieneLosAtributos() {
        assertEquals("Luna | especie: cuervo", new Familiar("Luna", "cuervo").toString());
    }

    @Test
    void prueba02_muestraFicha() {
        assertEquals("Luna | especie: cuervo", salida(() -> new Familiar("Luna", "cuervo").mostrarFicha()));
    }

    @Test
    void prueba03_rechazaNombreNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Familiar(null, "cuervo"));
    }

    @Test
    void prueba04_rechazaNombreEnBlanco() {
        assertThrows(IllegalArgumentException.class, () -> new Familiar(" \t", "cuervo"));
    }

    @Test
    void prueba05_rechazaEspecieNula() {
        assertThrows(IllegalArgumentException.class, () -> new Familiar("Luna", null));
    }

    @Test
    void prueba06_rechazaEspecieEnBlanco() {
        assertThrows(IllegalArgumentException.class, () -> new Familiar("Luna", " "));
    }

    @Test
    void prueba07_igualdadPorNombre() {
        identidad(new Familiar("Luna", "cuervo"), new Familiar("Luna", "zorro"), new Familiar("Sol", "cuervo"));
    }

    @Test
    void prueba08_mismoHashPorNombre() {
        assertEquals(new Familiar("Luna", "cuervo").hashCode(), new Familiar("Luna", "zorro").hashCode());
    }

    @Test
    void prueba09_atributosProtegidos() {
        campoPrivado(Familiar.class, "nombre", true);
        campoPrivado(Familiar.class, "especie", false);
    }

    @Test
    void prueba10_partidaDeReclutamiento() {
        assertEquals("Luna | especie: cuervo\nIguales: true", salida(() -> Partida.main(new String[0])));
    }
}
