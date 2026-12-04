package ies.puerto.es.mision2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision2Test {
    @Test
    void construyeAvatarDeTresFormas() {
        Avatar vacio = new Avatar();
        Avatar conId = new Avatar("PRUEBA-Avatar");
        Avatar completo = new Avatar("A1", "Luna", 2, 1);
        assertTrue(vacio.toString().contains("Avatar"));
        assertTrue(conId.toString().contains("PRUEBA-Avatar"));
        assertTrue(completo.toString().contains("x=2"));
        assertTrue(vacio.toString().contains("x=0"));
        assertTrue(conId.toString().contains("x=0"));
        assertNotEquals(vacio.toString(), new Avatar().toString());
        assertNotEquals(vacio, new Avatar());
        assertThrows(IllegalArgumentException.class, () -> new Avatar(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeAvatar() {
        Avatar primero = new Avatar("A1", "Luna", 2, 1);
        Avatar igual = new Avatar("A1", "Luna", 0, 0);
        Avatar tercero = new Avatar("A1", "Luna", 0, 0);
        Avatar distinto = new Avatar("A2", "Luna", 2, 1);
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
    void mueveAlAvatarHastaUnaCasillaOcupada() {
        Avatar primero = new Avatar("A1");
        Avatar segundo = new Avatar("A2", "Rival", 2, 1);
        assertFalse(primero.comparteCasillaCon(segundo));
        primero.mover(2, 1);
        assertTrue(primero.comparteCasillaCon(segundo));
        assertNotEquals(primero, segundo);
    }

    @Test
    void rechazaUnNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> new Avatar("A1", " ", 0, 0));
    }
}
