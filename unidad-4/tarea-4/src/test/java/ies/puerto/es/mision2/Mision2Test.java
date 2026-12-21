package ies.puerto.es.mision2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Mision2Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Arma.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Arma.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Arma.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Arma.class.getDeclaredField("danio").getModifiers()));
        assertEquals(int.class, Arma.class.getDeclaredField("danio").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Arma.class.getDeclaredField("durabilidad").getModifiers()));
        assertEquals(int.class, Arma.class.getDeclaredField("durabilidad").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Arma.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Guerrero.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Guerrero.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Guerrero.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Guerrero.class.getDeclaredField("nombre").getModifiers()));
        assertEquals(String.class, Guerrero.class.getDeclaredField("nombre").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Guerrero.class.getDeclaredField("arma").getModifiers()));
        assertEquals(Arma.class, Guerrero.class.getDeclaredField("arma").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Guerrero.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Mision2.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Arma arma1 = new Arma(), arma2 = new Arma();
        assertNotNull(arma1.getIdentificador());
        assertFalse(arma1.getIdentificador().isBlank());
        assertNotEquals(arma1.getIdentificador(), arma2.getIdentificador());
        assertEquals(20, arma1.getDanio());
        assertEquals(3, arma1.getDurabilidad()); } { Guerrero guerrero1 = new Guerrero(), guerrero2 = new Guerrero();
        assertNotNull(guerrero1.getIdentificador());
        assertFalse(guerrero1.getIdentificador().isBlank());
        assertNotEquals(guerrero1.getIdentificador(), guerrero2.getIdentificador());
        assertEquals("Guerrero", guerrero1.getNombre());
        assertNotNull(guerrero1.getArma());
        assertNotSame(guerrero1.getArma(), guerrero2.getArma()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Arma arma = new Arma("X", 20, 3);
        assertEquals("X", arma.getIdentificador());
        assertEquals(20, arma.getDanio());
        assertEquals(3, arma.getDurabilidad()); } { Guerrero guerrero = new Guerrero("X", "Guerrero", new Arma());
        assertEquals("X", guerrero.getIdentificador());
        assertEquals("Guerrero", guerrero.getNombre()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Arma(" "));
        assertThrows(IllegalArgumentException.class, ()->new Guerrero(" "));
        assertThrows(IllegalArgumentException.class, ()->new Guerrero().setNombre(" "));
        assertThrows(NullPointerException.class, ()->new Guerrero("X", "Guerrero", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Arma arma1 = new Arma("X"), arma2 = new Arma("X");
        assertEquals(arma1, arma2);
        assertEquals(arma1.hashCode(), arma2.hashCode());
        assertNotEquals(arma1, new Arma("Y"));
        assertNotEquals(arma1, null);
        assertTrue(arma1.toString().contains("X")); } { Guerrero guerrero1 = new Guerrero("X"), guerrero2 = new Guerrero("X");
        assertEquals(guerrero1, guerrero2);
        assertEquals(guerrero1.hashCode(), guerrero2.hashCode());
        assertNotEquals(guerrero1, new Guerrero("Y"));
        assertNotEquals(guerrero1, null);
        assertTrue(guerrero1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Arma arma = new Arma("A", 20, 2);
        assertEquals(20, arma.atacar());
        assertEquals(1, arma.getDurabilidad());
    }
    @Test
    void estadoTest() throws Exception {
        Arma arma = new Arma("A", 20, 0);
        assertEquals(0, arma.atacar());
        assertEquals(0, arma.getDurabilidad());
    }
    @Test
    void limitesTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Arma("A", 0, 1));
    }
    @Test
    void colaboracionTest() throws Exception {
        Arma arma = new Arma("A", 20, 1);
        Guerrero guerrero = new Guerrero("G", "Luz", arma);
        assertSame(arma, guerrero.getArma());
        assertEquals(20, guerrero.atacar());
        assertEquals(0, arma.getDurabilidad());
    }
    @Test
    void integracionTest() throws Exception {
        Guerrero guerrero = new Guerrero(); for(int indice = 0;indice<3;indice++)assertEquals(20, guerrero.atacar());
        assertEquals(0, guerrero.atacar());
    }
}
