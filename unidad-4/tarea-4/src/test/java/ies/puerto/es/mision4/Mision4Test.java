package ies.puerto.es.mision4;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Mision4Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Cerradura.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Cerradura.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Cerradura.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Cerradura.class.getDeclaredField("codigo").getModifiers()));
        assertEquals(String.class, Cerradura.class.getDeclaredField("codigo").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Cerradura.class.getDeclaredField("abierta").getModifiers()));
        assertEquals(boolean.class, Cerradura.class.getDeclaredField("abierta").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Cerradura.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Cofre.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Cofre.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Cofre.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Cofre.class.getDeclaredField("cerradura").getModifiers()));
        assertEquals(Cerradura.class, Cofre.class.getDeclaredField("cerradura").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Cofre.class.getDeclaredField("tesoro").getModifiers()));
        assertEquals(int.class, Cofre.class.getDeclaredField("tesoro").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Cofre.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Mision4.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Cerradura cerradura1 = new Cerradura(), cerradura2 = new Cerradura();
        assertNotNull(cerradura1.getIdentificador());
        assertFalse(cerradura1.getIdentificador().isBlank());
        assertNotEquals(cerradura1.getIdentificador(), cerradura2.getIdentificador());
        assertEquals("0000", cerradura1.getCodigo());
        assertEquals(false, cerradura1.getAbierta()); } { Cofre cofre1 = new Cofre(), cofre2 = new Cofre();
        assertNotNull(cofre1.getIdentificador());
        assertFalse(cofre1.getIdentificador().isBlank());
        assertNotEquals(cofre1.getIdentificador(), cofre2.getIdentificador());
        assertNotNull(cofre1.getCerradura());
        assertNotSame(cofre1.getCerradura(), cofre2.getCerradura());
        assertEquals(50, cofre1.getTesoro()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Cerradura cerradura = new Cerradura("X", "0000", false);
        assertEquals("X", cerradura.getIdentificador());
        assertEquals("0000", cerradura.getCodigo());
        assertEquals(false, cerradura.getAbierta()); } { Cofre cofre = new Cofre("X", new Cerradura(), 50);
        assertEquals("X", cofre.getIdentificador());
        assertEquals(50, cofre.getTesoro()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Cerradura(" "));
        assertThrows(IllegalArgumentException.class, ()->new Cofre(" "));
        assertThrows(NullPointerException.class, ()->new Cofre("X", null, 50)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Cerradura cerradura1 = new Cerradura("X"), cerradura2 = new Cerradura("X");
        assertEquals(cerradura1, cerradura2);
        assertEquals(cerradura1.hashCode(), cerradura2.hashCode());
        assertNotEquals(cerradura1, new Cerradura("Y"));
        assertNotEquals(cerradura1, null);
        assertTrue(cerradura1.toString().contains("X")); } { Cofre cofre1 = new Cofre("X"), cofre2 = new Cofre("X");
        assertEquals(cofre1, cofre2);
        assertEquals(cofre1.hashCode(), cofre2.hashCode());
        assertNotEquals(cofre1, new Cofre("Y"));
        assertNotEquals(cofre1, null);
        assertTrue(cofre1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Cerradura cerradura = new Cerradura();
        assertFalse(cerradura.intentarAbrir("1111"));
        assertFalse(cerradura.getAbierta());
    }
    @Test
    void estadoTest() throws Exception {
        Cerradura cerradura = new Cerradura();
        assertTrue(cerradura.intentarAbrir("0000"));
        cerradura.cerrar();
        assertFalse(cerradura.getAbierta());
    }
    @Test
    void limitesTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Cerradura("C", "abc", false));
    }
    @Test
    void colaboracionTest() throws Exception {
        Cerradura cerradura = new Cerradura();
        Cofre cofre = new Cofre("F", cerradura, 50);
        assertSame(cerradura, cofre.getCerradura());
        assertTrue(cofre.abrir("0000"));
        assertTrue(cerradura.getAbierta());
    }
    @Test
    void integracionTest() throws Exception {
        Cofre cofre = new Cofre();
        assertEquals(0, cofre.recoger());
        cofre.abrir("0000");
        assertEquals(50, cofre.recoger());
        assertEquals(0, cofre.recoger());
    }
}
