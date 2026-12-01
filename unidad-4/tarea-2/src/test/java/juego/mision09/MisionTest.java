package juego.mision09;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static evaluacion.VerificarJuego.*;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {
    private static final LocalDate FECHA = LocalDate.of(2024, 2, 29);

    @Test
    void prueba01_llegadaEnFebreroBisiesto() {
        assertEquals(LocalDate.of(2024, 2, 1), new Aventurero("Águila", FECHA).inicioMesIngreso());
    }

    @Test
    void prueba02_llegadaElPrimerDia() {
        LocalDate primero = LocalDate.of(2026, 12, 1);
        assertEquals(primero, new Aventurero("Águila", primero).inicioMesIngreso());
    }

    @Test
    void prueba03_llegadaEnFechaMaxima() {
        assertEquals(LocalDate.MAX.withDayOfMonth(1), new Aventurero("Águila", LocalDate.MAX).inicioMesIngreso());
    }

    @Test
    void prueba04_validaElIngreso() {
        assertThrows(IllegalArgumentException.class, () -> new Aventurero(null, FECHA));
        assertThrows(IllegalArgumentException.class, () -> new Aventurero(" ", FECHA));
        assertThrows(IllegalArgumentException.class, () -> new Aventurero("Águila", null));
    }

    @Test
    void prueba05_fichaDelAventurero() {
        assertEquals("Águila | ingreso: 2024-02-29", new Aventurero("Águila", FECHA).toString());
    }

    @Test
    void prueba06_identidadPorAlias() {
        identidad(new Aventurero("Águila", FECHA), new Aventurero("Águila", FECHA.plusDays(2)), new Aventurero("Lobo", FECHA));
        campoPrivado(Aventurero.class, "alias", true);
        campoPrivado(Aventurero.class, "fechaIngreso", false);
    }

    @Test
    void prueba07_vocalesEnMayusculaYTildes() {
        assertEquals(4, Alias.contarVocalesDelAlias("Águila"));
        assertEquals(22, Alias.contarVocalesDelAlias("aeiouAEIOUáéíóúÁÉÍÓÚüÜ"));
    }

    @Test
    void prueba08_ignoraConsonantesYSimbolos() {
        assertEquals(0, Alias.contarVocalesDelAlias("Yy ñ 42 !"));
    }

    @Test
    void prueba09_aliasVacioONulo() {
        assertEquals(0, Alias.contarVocalesDelAlias(""));
        assertThrows(IllegalArgumentException.class, () -> Alias.contarVocalesDelAlias(null));
    }

    @Test
    void prueba10_partidaDelGremio() {
        assertEquals("4\n2024-02-01", salida(() -> Partida.main(new String[0])));
    }
}
