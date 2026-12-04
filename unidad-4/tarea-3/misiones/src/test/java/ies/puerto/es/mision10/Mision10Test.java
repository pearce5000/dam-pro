package ies.puerto.es.mision10;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision10Test {
    @Test
    void construyeDronDeTresFormas() {
        Dron vacio = new Dron();
        Dron conId = new Dron("PRUEBA-Dron");
        Dron completo = new Dron("D1", "Vega", 3);
        assertTrue(vacio.toString().contains("Dron"));
        assertTrue(conId.toString().contains("PRUEBA-Dron"));
        assertTrue(completo.toString().contains("sector=3"));
        assertTrue(vacio.toString().contains("sector=0"));
        assertTrue(conId.toString().contains("sector=0"));
        assertNotEquals(vacio.toString(), new Dron().toString());
        assertNotEquals(vacio, new Dron());
        assertThrows(IllegalArgumentException.class, () -> new Dron(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeDron() {
        Dron primero = new Dron("D1", "Vega", 3);
        Dron igual = new Dron("D1", "Vega", 0);
        Dron tercero = new Dron("D1", "Vega", 0);
        Dron distinto = new Dron("D2", "Vega", 3);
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
    void cuentaCadaConstruccionValidaUnaSolaVez() {
        int totalInicial = Dron.getTotalCreados();
        Dron primero = new Dron();
        Dron segundo = new Dron("D2");
        Dron tercero = new Dron("D3", "Vega", 2);
        primero.moverA(3);
        assertEquals(3, primero.getSector());
        assertEquals(0, segundo.getSector());
        assertEquals(2, tercero.getSector());
        assertEquals(totalInicial + 3, Dron.getTotalCreados());
        assertThrows(IllegalArgumentException.class, () -> new Dron("D4", " ", 0));
        assertEquals(totalInicial + 3, Dron.getTotalCreados());
    }
}
