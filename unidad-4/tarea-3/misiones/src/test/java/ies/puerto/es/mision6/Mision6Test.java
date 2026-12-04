package ies.puerto.es.mision6;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision6Test {
    @Test
    void construyePersonajeDeTresFormas() {
        Personaje vacio = new Personaje();
        Personaje conId = new Personaje("PRUEBA-Personaje");
        Personaje completo = new Personaje("P1", "Ada", 45, 80);
        assertTrue(vacio.toString().contains("Personaje"));
        assertTrue(conId.toString().contains("PRUEBA-Personaje"));
        assertTrue(completo.toString().contains("vida=45"));
        assertTrue(vacio.toString().contains("vida=100"));
        assertTrue(conId.toString().contains("vida=100"));
        assertNotEquals(vacio.toString(), new Personaje().toString());
        assertNotEquals(vacio, new Personaje());
        assertThrows(IllegalArgumentException.class, () -> new Personaje(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDePersonaje() {
        Personaje primero = new Personaje("P1", "Ada", 45, 80);
        Personaje igual = new Personaje("P1", "Ada", 80, 80);
        Personaje tercero = new Personaje("P1", "Ada", 80, 80);
        Personaje distinto = new Personaje("P2", "Ada", 45, 80);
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
    void limitaLaVidaYRechazaCurarASero() {
        Personaje personaje = new Personaje("P1");
        personaje.recibirDanio(30);
        assertTrue(personaje.curar(50));
        assertEquals(100, personaje.getVida());
        personaje.recibirDanio(150);
        assertEquals(0, personaje.getVida());
        assertFalse(personaje.estaActivo());
        assertFalse(personaje.curar(10));
    }

    @Test
    void rechazaVidaInicialNegativa() {
        assertThrows(IllegalArgumentException.class, () -> new Personaje("P1", "Luna", -1, 100));
    }
}
