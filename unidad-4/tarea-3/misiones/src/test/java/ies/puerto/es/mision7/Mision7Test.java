package ies.puerto.es.mision7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision7Test {
    @Test
    void construyeMonederoDeTresFormas() {
        Monedero vacio = new Monedero();
        Monedero conId = new Monedero("PRUEBA-Monedero");
        Monedero completo = new Monedero("M1", 30);
        assertTrue(vacio.toString().contains("Monedero"));
        assertTrue(conId.toString().contains("PRUEBA-Monedero"));
        assertTrue(completo.toString().contains("saldo=30"));
        assertTrue(vacio.toString().contains("saldo=0"));
        assertTrue(conId.toString().contains("saldo=0"));
        assertNotEquals(vacio.toString(), new Monedero().toString());
        assertNotEquals(vacio, new Monedero());
        assertThrows(IllegalArgumentException.class, () -> new Monedero(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeMonedero() {
        Monedero primero = new Monedero("M1", 30);
        Monedero igual = new Monedero("M1", 0);
        Monedero tercero = new Monedero("M1", 0);
        Monedero distinto = new Monedero("M2", 30);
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
    void permiteGastarElSaldoExacto() {
        Monedero monedero = new Monedero("M1");
        monedero.anadirMonedas(30);
        assertTrue(monedero.gastar(25));
        assertFalse(monedero.gastar(6));
        assertEquals(5, monedero.getSaldo());
        assertTrue(monedero.gastar(5));
        assertEquals(0, monedero.getSaldo());
    }

    @Test
    void rechazaUnSaldoInicialNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Monedero("M1", -1));
    }
}
