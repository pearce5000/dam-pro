package ies.puerto.es.mision5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision5Test {
    @Test
    void construyeCronometroCarreraDeTresFormas() {
        CronometroCarrera vacio = new CronometroCarrera();
        CronometroCarrera conId = new CronometroCarrera("PRUEBA-CronometroCarrera");
        CronometroCarrera completo = new CronometroCarrera("C1", 2, 68);
        assertTrue(vacio.toString().contains("CronometroCarrera"));
        assertTrue(conId.toString().contains("PRUEBA-CronometroCarrera"));
        assertTrue(completo.toString().contains("mejorTiempo=68"));
        assertTrue(vacio.toString().contains("vueltas=0"));
        assertTrue(conId.toString().contains("vueltas=0"));
        assertNotEquals(vacio.toString(), new CronometroCarrera().toString());
        assertNotEquals(vacio, new CronometroCarrera());
        assertThrows(IllegalArgumentException.class, () -> new CronometroCarrera(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeCronometroCarrera() {
        CronometroCarrera primero = new CronometroCarrera("C1", 2, 68);
        CronometroCarrera igual = new CronometroCarrera("C1", 0, 0);
        CronometroCarrera tercero = new CronometroCarrera("C1", 0, 0);
        CronometroCarrera distinto = new CronometroCarrera("C2", 2, 68);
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
    void registraLasVueltasYElMejorTiempo() {
        CronometroCarrera cronometro = new CronometroCarrera("C1");
        assertEquals(0, cronometro.getMejorTiempo());
        cronometro.registrarVuelta(72);
        cronometro.registrarVuelta(68);
        cronometro.registrarVuelta(70);
        assertEquals(3, cronometro.getVueltas());
        assertEquals(68, cronometro.getMejorTiempo());
        assertThrows(IllegalArgumentException.class, () -> cronometro.registrarVuelta(0));
    }

    @Test
    void rechazaVueltasYTiempoIncoherentes() {
        assertThrows(IllegalArgumentException.class, () -> new CronometroCarrera("C1", 0, 68));
    }
}
