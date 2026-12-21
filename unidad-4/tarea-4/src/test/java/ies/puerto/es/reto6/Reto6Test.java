package ies.puerto.es.reto6;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Reto6Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Arma.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Arma.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Arma.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Arma.class.getDeclaredField("danio").getModifiers()));
        assertEquals(int.class, Arma.class.getDeclaredField("danio").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Arma.class.getDeclaredField("municion").getModifiers()));
        assertEquals(int.class, Arma.class.getDeclaredField("municion").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Arma.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Escudo.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Escudo.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Escudo.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Escudo.class.getDeclaredField("resistencia").getModifiers()));
        assertEquals(int.class, Escudo.class.getDeclaredField("resistencia").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Escudo.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Nave.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Nave.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("vida").getModifiers()));
        assertEquals(int.class, Nave.class.getDeclaredField("vida").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("arma").getModifiers()));
        assertEquals(Arma.class, Nave.class.getDeclaredField("arma").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("escudo").getModifiers()));
        assertEquals(Escudo.class, Nave.class.getDeclaredField("escudo").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Nave.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Reto6.class.getMethod("main", String[].class);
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
        assertEquals(5, arma1.getMunicion()); } { Escudo escudo1 = new Escudo(), escudo2 = new Escudo();
        assertNotNull(escudo1.getIdentificador());
        assertFalse(escudo1.getIdentificador().isBlank());
        assertNotEquals(escudo1.getIdentificador(), escudo2.getIdentificador());
        assertEquals(50, escudo1.getResistencia()); } { Nave nave1 = new Nave(), nave2 = new Nave();
        assertNotNull(nave1.getIdentificador());
        assertFalse(nave1.getIdentificador().isBlank());
        assertNotEquals(nave1.getIdentificador(), nave2.getIdentificador());
        assertEquals(100, nave1.getVida());
        assertNotNull(nave1.getArma());
        assertNotSame(nave1.getArma(), nave2.getArma());
        assertNotNull(nave1.getEscudo());
        assertNotSame(nave1.getEscudo(), nave2.getEscudo()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Arma arma = new Arma("X", 20, 5);
        assertEquals("X", arma.getIdentificador());
        assertEquals(20, arma.getDanio());
        assertEquals(5, arma.getMunicion()); } { Escudo escudo = new Escudo("X", 50);
        assertEquals("X", escudo.getIdentificador());
        assertEquals(50, escudo.getResistencia()); } { Nave nave = new Nave("X", 100, new Arma(), new Escudo());
        assertEquals("X", nave.getIdentificador());
        assertEquals(100, nave.getVida()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Arma(" "));
        assertThrows(IllegalArgumentException.class, ()->new Escudo(" "));
        assertThrows(IllegalArgumentException.class, ()->new Nave(" "));
        assertThrows(NullPointerException.class, ()->new Nave("X", 100, null, new Escudo()));
        assertThrows(NullPointerException.class, ()->new Nave("X", 100, new Arma(), null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Arma arma1 = new Arma("X"), arma2 = new Arma("X");
        assertEquals(arma1, arma2);
        assertEquals(arma1.hashCode(), arma2.hashCode());
        assertNotEquals(arma1, new Arma("Y"));
        assertNotEquals(arma1, null);
        assertTrue(arma1.toString().contains("X")); } { Escudo escudo1 = new Escudo("X"), escudo2 = new Escudo("X");
        assertEquals(escudo1, escudo2);
        assertEquals(escudo1.hashCode(), escudo2.hashCode());
        assertNotEquals(escudo1, new Escudo("Y"));
        assertNotEquals(escudo1, null);
        assertTrue(escudo1.toString().contains("X")); } { Nave nave1 = new Nave("X"), nave2 = new Nave("X");
        assertEquals(nave1, nave2);
        assertEquals(nave1.hashCode(), nave2.hashCode());
        assertNotEquals(nave1, new Nave("Y"));
        assertNotEquals(nave1, null);
        assertTrue(nave1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Arma arma = new Arma("A", 20, 1);
        assertEquals(20, arma.disparar());
        assertEquals(0, arma.disparar());
    }
    @Test
    void estadoTest() throws Exception {
        Escudo escudo = new Escudo("E", 50);
        assertEquals(20, escudo.absorber(70));
        assertEquals(0, escudo.getResistencia());
    }
    @Test
    void limitesTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Nave("N", 101, new Arma(), new Escudo()));
    }
    @Test
    void colaboracionTest() throws Exception {
        Arma arma = new Arma();
        Escudo escudo = new Escudo();
        Nave nave = new Nave("N", 100, arma, escudo);
        assertSame(arma, nave.getArma());
        assertSame(escudo, nave.getEscudo());
        nave.recibirImpacto(70);
        assertEquals(80, nave.getVida());
        assertEquals(0, escudo.getResistencia());
    }
    @Test
    void integracionTest() throws Exception {
        Nave nave = new Nave();
        nave.recibirImpacto(999);
        assertEquals(0, nave.getVida());
        assertEquals(0, nave.disparar());
        assertEquals(5, nave.getArma().getMunicion());
    }
}
