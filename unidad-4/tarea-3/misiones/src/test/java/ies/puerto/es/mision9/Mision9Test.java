package ies.puerto.es.mision9;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision9Test {
    @Test
    void construyeMarcadorArcadeDeTresFormas() {
        MarcadorArcade vacio = new MarcadorArcade();
        MarcadorArcade conId = new MarcadorArcade("PRUEBA-MarcadorArcade");
        MarcadorArcade completo = new MarcadorArcade("M1", 40);
        assertTrue(vacio.toString().contains("MarcadorArcade"));
        assertTrue(conId.toString().contains("PRUEBA-MarcadorArcade"));
        assertTrue(completo.toString().contains("puntos=40"));
        assertTrue(vacio.toString().contains("puntos=0"));
        assertTrue(conId.toString().contains("puntos=0"));
        assertNotEquals(vacio.toString(), new MarcadorArcade().toString());
        assertNotEquals(vacio, new MarcadorArcade());
        assertThrows(IllegalArgumentException.class, () -> new MarcadorArcade(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeMarcadorArcade() {
        MarcadorArcade primero = new MarcadorArcade("M1", 40);
        MarcadorArcade igual = new MarcadorArcade("M1", 0);
        MarcadorArcade tercero = new MarcadorArcade("M1", 0);
        MarcadorArcade distinto = new MarcadorArcade("M2", 40);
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
    void calculaElPremioYLoSumaAUnSoloMarcador() {
        MarcadorArcade primero = new MarcadorArcade();
        MarcadorArcade segundo = new MarcadorArcade();
        assertNotEquals(primero, segundo);
        int premio = MarcadorArcade.calcularPremio(3, 5);
        assertEquals(40, premio);
        primero.sumarPuntos(premio);
        assertEquals(40, primero.getPuntos());
        assertEquals(0, segundo.getPuntos());
    }

    @Test
    void rechazaLosPuntosInicialesNegativos() {
        assertThrows(IllegalArgumentException.class, () -> new MarcadorArcade("M1", -1));
    }
}
