package ies.puerto.es.mision8;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision8Test {
    @Test
    void construyeSalaMultijugadorDeTresFormas() {
        SalaMultijugador vacio = new SalaMultijugador();
        SalaMultijugador conId = new SalaMultijugador("PRUEBA-SalaMultijugador");
        SalaMultijugador completo = new SalaMultijugador("S1", "AB12CD", true);
        assertTrue(vacio.toString().contains("SalaMultijugador"));
        assertTrue(conId.toString().contains("PRUEBA-SalaMultijugador"));
        assertTrue(completo.toString().contains("ocupada=true"));
        assertTrue(vacio.toString().contains("ocupada=false"));
        assertTrue(conId.toString().contains("ocupada=false"));
        assertNotEquals(vacio.toString(), new SalaMultijugador().toString());
        assertNotEquals(vacio, new SalaMultijugador());
        assertThrows(IllegalArgumentException.class, () -> new SalaMultijugador(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeSalaMultijugador() {
        SalaMultijugador primero = new SalaMultijugador("S1", "AB12CD", true);
        SalaMultijugador igual = new SalaMultijugador("S1", "AB12CD", false);
        SalaMultijugador tercero = new SalaMultijugador("S1", "AB12CD", false);
        SalaMultijugador distinto = new SalaMultijugador("S2", "AB12CD", true);
        assertTrue(primero.equals(primero));
        assertEquals(primero, igual);
        assertEquals(igual, primero);
        assertEquals(igual, tercero);
        assertEquals(primero, tercero);
        assertEquals(primero.hashCode(), igual.hashCode());
        assertNotEquals(primero, distinto);
        assertFalse(primero.equals(null));
        assertFalse(primero.equals("otro tipo"));
    }

    @Test
    void validaElFormatoYAdmiteUnaEntrada() {
        assertTrue(SalaMultijugador.esCodigoValido("AB12CD"));
        assertFalse(SalaMultijugador.esCodigoValido("ab12cd"));
        assertFalse(SalaMultijugador.esCodigoValido(null));
        SalaMultijugador sala = new SalaMultijugador("S1", "AB12CD", false);
        assertFalse(sala.entrar("AB12CC"));
        assertFalse(sala.estaOcupada());
        assertTrue(sala.entrar("AB12CD"));
        assertTrue(sala.estaOcupada());
        assertFalse(sala.entrar("AB12CD"));
        assertFalse(sala.toString().contains("AB12CD"));
    }

    @Test
    void rechazaUnCodigoInicialInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new SalaMultijugador("S1", "CORTO", false));
    }
}
