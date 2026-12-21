package ies.puerto.es.mision0;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Mision0Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Pila.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Pila.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Pila.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Pila.class.getDeclaredField("capacidad").getModifiers()));
        assertEquals(int.class, Pila.class.getDeclaredField("capacidad").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Pila.class.getDeclaredField("energia").getModifiers()));
        assertEquals(int.class, Pila.class.getDeclaredField("energia").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Pila.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Mando.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Mando.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Mando.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Mando.class.getDeclaredField("modelo").getModifiers()));
        assertEquals(String.class, Mando.class.getDeclaredField("modelo").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Mando.class.getDeclaredField("pila").getModifiers()));
        assertEquals(Pila.class, Mando.class.getDeclaredField("pila").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Mando.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Mision0.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Pila pila1 = new Pila(), pila2 = new Pila();
        assertNotNull(pila1.getIdentificador());
        assertFalse(pila1.getIdentificador().isBlank());
        assertNotEquals(pila1.getIdentificador(), pila2.getIdentificador());
        assertEquals(10, pila1.getCapacidad());
        assertEquals(10, pila1.getEnergia()); } { Mando mando1 = new Mando(), mando2 = new Mando();
        assertNotNull(mando1.getIdentificador());
        assertFalse(mando1.getIdentificador().isBlank());
        assertNotEquals(mando1.getIdentificador(), mando2.getIdentificador());
        assertEquals("Arcade", mando1.getModelo());
        assertNotNull(mando1.getPila());
        assertNotSame(mando1.getPila(), mando2.getPila()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Pila pila = new Pila("X", 10, 10);
        assertEquals("X", pila.getIdentificador());
        assertEquals(10, pila.getCapacidad());
        assertEquals(10, pila.getEnergia()); } { Mando mando = new Mando("X", "Arcade", new Pila());
        assertEquals("X", mando.getIdentificador());
        assertEquals("Arcade", mando.getModelo()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Pila(" "));
        assertThrows(IllegalArgumentException.class, ()->new Mando(" "));
        assertThrows(IllegalArgumentException.class, ()->new Mando().setModelo(" "));
        assertThrows(NullPointerException.class, ()->new Mando("X", "Arcade", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Pila pila1 = new Pila("X"), pila2 = new Pila("X");
        assertEquals(pila1, pila2);
        assertEquals(pila1.hashCode(), pila2.hashCode());
        assertNotEquals(pila1, new Pila("Y"));
        assertNotEquals(pila1, null);
        assertTrue(pila1.toString().contains("X")); } { Mando mando1 = new Mando("X"), mando2 = new Mando("X");
        assertEquals(mando1, mando2);
        assertEquals(mando1.hashCode(), mando2.hashCode());
        assertNotEquals(mando1, new Mando("Y"));
        assertNotEquals(mando1, null);
        assertTrue(mando1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Pila pila = new Pila("P", 3, 3);
        assertTrue(pila.consumir(2));
        assertEquals(1, pila.getEnergia());
    }
    @Test
    void estadoTest() throws Exception {
        Pila pila = new Pila("P", 3, 1);
        assertFalse(pila.consumir(2));
        assertEquals(1, pila.getEnergia());
    }
    @Test
    void limitesTest() throws Exception {
        Pila pila = new Pila("P", 3, 1);
        pila.recargar(9);
        assertEquals(3, pila.getEnergia());
    }
    @Test
    void colaboracionTest() throws Exception {
        Pila pila = new Pila("P", 3, 1);
        Mando mando = new Mando("M", "Arcade", pila);
        assertSame(pila, mando.getPila());
        assertTrue(mando.pulsarBoton());
        assertFalse(mando.pulsarBoton());
    }
    @Test
    void integracionTest() throws Exception {
        Mando mando = new Mando();
        assertThrows(IllegalArgumentException.class, ()->mando.recargar(0));
    }
}
