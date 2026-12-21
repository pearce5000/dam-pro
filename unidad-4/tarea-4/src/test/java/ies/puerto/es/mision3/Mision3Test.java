package ies.puerto.es.mision3;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Mision3Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Bateria.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Bateria.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Bateria.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Bateria.class.getDeclaredField("capacidad").getModifiers()));
        assertEquals(int.class, Bateria.class.getDeclaredField("capacidad").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Bateria.class.getDeclaredField("energia").getModifiers()));
        assertEquals(int.class, Bateria.class.getDeclaredField("energia").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Bateria.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Robot.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Robot.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Robot.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Robot.class.getDeclaredField("nombre").getModifiers()));
        assertEquals(String.class, Robot.class.getDeclaredField("nombre").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Robot.class.getDeclaredField("sector").getModifiers()));
        assertEquals(int.class, Robot.class.getDeclaredField("sector").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Robot.class.getDeclaredField("bateria").getModifiers()));
        assertEquals(Bateria.class, Robot.class.getDeclaredField("bateria").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Robot.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Mision3.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Bateria bateria1 = new Bateria(), bateria2 = new Bateria();
        assertNotNull(bateria1.getIdentificador());
        assertFalse(bateria1.getIdentificador().isBlank());
        assertNotEquals(bateria1.getIdentificador(), bateria2.getIdentificador());
        assertEquals(10, bateria1.getCapacidad());
        assertEquals(10, bateria1.getEnergia()); } { Robot robot1 = new Robot(), robot2 = new Robot();
        assertNotNull(robot1.getIdentificador());
        assertFalse(robot1.getIdentificador().isBlank());
        assertNotEquals(robot1.getIdentificador(), robot2.getIdentificador());
        assertEquals("Robot", robot1.getNombre());
        assertEquals(0, robot1.getSector());
        assertNotNull(robot1.getBateria());
        assertNotSame(robot1.getBateria(), robot2.getBateria()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Bateria bateria = new Bateria("X", 10, 10);
        assertEquals("X", bateria.getIdentificador());
        assertEquals(10, bateria.getCapacidad());
        assertEquals(10, bateria.getEnergia()); } { Robot robot = new Robot("X", "Robot", 0, new Bateria());
        assertEquals("X", robot.getIdentificador());
        assertEquals("Robot", robot.getNombre());
        assertEquals(0, robot.getSector()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Bateria(" "));
        assertThrows(IllegalArgumentException.class, ()->new Robot(" "));
        assertThrows(IllegalArgumentException.class, ()->new Robot().setNombre(" "));
        assertThrows(NullPointerException.class, ()->new Robot("X", "Robot", 0, null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Bateria bateria1 = new Bateria("X"), bateria2 = new Bateria("X");
        assertEquals(bateria1, bateria2);
        assertEquals(bateria1.hashCode(), bateria2.hashCode());
        assertNotEquals(bateria1, new Bateria("Y"));
        assertNotEquals(bateria1, null);
        assertTrue(bateria1.toString().contains("X")); } { Robot robot1 = new Robot("X"), robot2 = new Robot("X");
        assertEquals(robot1, robot2);
        assertEquals(robot1.hashCode(), robot2.hashCode());
        assertNotEquals(robot1, new Robot("Y"));
        assertNotEquals(robot1, null);
        assertTrue(robot1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Bateria bateria = new Bateria("B", 3, 1);
        assertFalse(bateria.consumir(2));
        assertEquals(1, bateria.getEnergia());
    }
    @Test
    void estadoTest() throws Exception {
        Bateria bateria = new Bateria("B", 3, 1);
        bateria.recargar(20);
        assertEquals(3, bateria.getEnergia());
    }
    @Test
    void limitesTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Bateria("B", 3, 4));
    }
    @Test
    void colaboracionTest() throws Exception {
        Bateria bateria = new Bateria("B", 2, 1);
        Robot robot = new Robot("R", "Explorador", 0, bateria);
        assertSame(bateria, robot.getBateria());
        assertTrue(robot.mover());
        assertEquals(1, robot.getSector());
        assertEquals(0, bateria.getEnergia());
    }
    @Test
    void integracionTest() throws Exception {
        Robot robot = new Robot("R", "Robot", 2, new Bateria("B", 2, 0));
        assertFalse(robot.mover());
        assertEquals(2, robot.getSector());
        robot.recargar(1);
        assertTrue(robot.mover());
    }
}
