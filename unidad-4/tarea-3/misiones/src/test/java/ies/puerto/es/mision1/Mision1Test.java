package ies.puerto.es.mision1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision1Test {
    @Test
    void construyeKartDeTresFormas() {
        Kart vacio = new Kart();
        Kart conId = new Kart("PRUEBA-Kart");
        Kart completo = new Kart("K1", "Cometa", 35, 100);
        assertTrue(vacio.toString().contains("Kart"));
        assertTrue(conId.toString().contains("PRUEBA-Kart"));
        assertTrue(completo.toString().contains("velocidad=35"));
        assertTrue(vacio.toString().contains("velocidadMaxima=80"));
        assertTrue(conId.toString().contains("velocidadMaxima=80"));
        assertNotEquals(vacio.toString(), new Kart().toString());
        assertNotEquals(vacio, new Kart());
        assertThrows(IllegalArgumentException.class, () -> new Kart(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeKart() {
        Kart primero = new Kart("K1", "Cometa", 35, 100);
        Kart igual = new Kart("K1", "Rayo", 0, 80);
        Kart tercero = new Kart("K1", "Rayo", 0, 80);
        Kart distinto = new Kart("K2", "Cometa", 35, 100);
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
    void limitaLaVelocidadYConservaLaIdentidad() {
        Kart kart = new Kart("K1");
        Kart copia = new Kart("K1", "Otro", 10, 100);
        int hashInicial = kart.hashCode();
        kart.acelerar(90);
        assertEquals(80, kart.getVelocidad());
        assertEquals(copia, kart);
        assertEquals(hashInicial, kart.hashCode());
        assertTrue(kart.toString().contains("velocidad=80"));
        assertThrows(IllegalArgumentException.class, () -> kart.acelerar(0));
    }

    @Test
    void rechazaUnaVelocidadInicialImposible() {
        assertThrows(IllegalArgumentException.class, () -> new Kart("K1", "Cometa", 90, 80));
    }
}
