package ies.puerto.es.mision3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision3Test {
    @Test
    void construyePuertaSecretaDeTresFormas() {
        PuertaSecreta vacio = new PuertaSecreta();
        PuertaSecreta conId = new PuertaSecreta("PRUEBA-PuertaSecreta");
        PuertaSecreta completo = new PuertaSecreta("P1", "0427", true);
        assertTrue(vacio.toString().contains("PuertaSecreta"));
        assertTrue(conId.toString().contains("PRUEBA-PuertaSecreta"));
        assertTrue(completo.toString().contains("abierta=true"));
        assertTrue(vacio.toString().contains("abierta=false"));
        assertTrue(conId.toString().contains("abierta=false"));
        assertNotEquals(vacio.toString(), new PuertaSecreta().toString());
        assertNotEquals(vacio, new PuertaSecreta());
        assertThrows(IllegalArgumentException.class, () -> new PuertaSecreta(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDePuertaSecreta() {
        PuertaSecreta primero = new PuertaSecreta("P1", "0427", true);
        PuertaSecreta igual = new PuertaSecreta("P1", "0427", false);
        PuertaSecreta tercero = new PuertaSecreta("P1", "0427", false);
        PuertaSecreta distinto = new PuertaSecreta("P2", "0427", true);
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
    void abreSoloConElCodigoCorrecto() {
        PuertaSecreta puerta = new PuertaSecreta("P1", "0427", false);
        assertFalse(puerta.intentarAbrir("9999"));
        assertFalse(puerta.estaAbierta());
        assertTrue(puerta.intentarAbrir("0427"));
        assertTrue(puerta.estaAbierta());
        assertFalse(puerta.toString().contains("0427"));
        assertFalse(puerta.intentarAbrir("9999"));
        assertTrue(puerta.estaAbierta());
        puerta.cerrar();
        assertFalse(puerta.estaAbierta());
    }

    @Test
    void rechazaUnCodigoInicialInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new PuertaSecreta("P1", "427", false));
    }
}
