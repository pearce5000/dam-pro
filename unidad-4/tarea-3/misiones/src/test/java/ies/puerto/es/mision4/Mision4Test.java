package ies.puerto.es.mision4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Mision4Test {
    @Test
    void construyeRobotExploradorDeTresFormas() {
        RobotExplorador vacio = new RobotExplorador();
        RobotExplorador conId = new RobotExplorador("PRUEBA-RobotExplorador");
        RobotExplorador completo = new RobotExplorador("R1", 3, 10);
        assertTrue(vacio.toString().contains("RobotExplorador"));
        assertTrue(conId.toString().contains("PRUEBA-RobotExplorador"));
        assertTrue(completo.toString().contains("energia=3"));
        assertTrue(vacio.toString().contains("energia=10"));
        assertTrue(conId.toString().contains("energia=10"));
        assertNotEquals(vacio.toString(), new RobotExplorador().toString());
        assertNotEquals(vacio, new RobotExplorador());
        assertThrows(IllegalArgumentException.class, () -> new RobotExplorador(" "));
    }

    @Test
    void respetaElContratoDeIgualdadDeRobotExplorador() {
        RobotExplorador primero = new RobotExplorador("R1", 3, 10);
        RobotExplorador igual = new RobotExplorador("R1", 10, 10);
        RobotExplorador tercero = new RobotExplorador("R1", 10, 10);
        RobotExplorador distinto = new RobotExplorador("R2", 3, 10);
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
    void consumeYRecargaDentroDeLaCapacidad() {
        RobotExplorador robot = new RobotExplorador("R1");
        assertTrue(robot.consumirEnergia(7));
        assertEquals(3, robot.getEnergia());
        assertFalse(robot.consumirEnergia(4));
        assertEquals(3, robot.getEnergia());
        robot.recargar(9);
        assertEquals(10, robot.getEnergia());
    }

    @Test
    void rechazaUnaEnergiaInicialSuperiorALaCapacidad() {
        assertThrows(IllegalArgumentException.class, () -> new RobotExplorador("R1", 11, 10));
    }
}
