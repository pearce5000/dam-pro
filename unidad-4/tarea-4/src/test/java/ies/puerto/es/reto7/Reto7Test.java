package ies.puerto.es.reto7;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Reto7Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Objeto.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Objeto.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Objeto.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Objeto.class.getDeclaredField("nombre").getModifiers()));
        assertEquals(String.class, Objeto.class.getDeclaredField("nombre").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Objeto.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Inventario.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Inventario.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Inventario.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Inventario.class.getDeclaredField("elementos").getModifiers()));
        assertEquals(Objeto[].class, Inventario.class.getDeclaredField("elementos").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Inventario.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Aventurero.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Aventurero.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Aventurero.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Aventurero.class.getDeclaredField("inventario").getModifiers()));
        assertEquals(Inventario.class, Aventurero.class.getDeclaredField("inventario").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Aventurero.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Reto7.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Objeto objeto1 = new Objeto(), objeto2 = new Objeto();
        assertNotNull(objeto1.getIdentificador());
        assertFalse(objeto1.getIdentificador().isBlank());
        assertNotEquals(objeto1.getIdentificador(), objeto2.getIdentificador());
        assertEquals("Gema", objeto1.getNombre()); } { Inventario inventario1 = new Inventario(), inventario2 = new Inventario();
        assertNotNull(inventario1.getIdentificador());
        assertFalse(inventario1.getIdentificador().isBlank());
        assertNotEquals(inventario1.getIdentificador(), inventario2.getIdentificador());
        assertEquals(3, inventario1.getElementos().length); } { Aventurero aventurero1 = new Aventurero(), aventurero2 = new Aventurero();
        assertNotNull(aventurero1.getIdentificador());
        assertFalse(aventurero1.getIdentificador().isBlank());
        assertNotEquals(aventurero1.getIdentificador(), aventurero2.getIdentificador());
        assertNotNull(aventurero1.getInventario());
        assertNotSame(aventurero1.getInventario(), aventurero2.getInventario()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Objeto objeto = new Objeto("X", "Gema");
        assertEquals("X", objeto.getIdentificador());
        assertEquals("Gema", objeto.getNombre()); } { Inventario inventario = new Inventario("X", new Objeto[3]);
        assertEquals("X", inventario.getIdentificador()); } { Aventurero aventurero = new Aventurero("X", new Inventario());
        assertEquals("X", aventurero.getIdentificador()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Objeto(" "));
        assertThrows(IllegalArgumentException.class, ()->new Objeto().setNombre(" "));
        assertThrows(IllegalArgumentException.class, ()->new Inventario(" "));
        assertThrows(NullPointerException.class, ()->new Inventario("X", null));
        assertThrows(IllegalArgumentException.class, ()->new Aventurero(" "));
        assertThrows(NullPointerException.class, ()->new Aventurero("X", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Objeto objeto1 = new Objeto("X"), objeto2 = new Objeto("X");
        assertEquals(objeto1, objeto2);
        assertEquals(objeto1.hashCode(), objeto2.hashCode());
        assertNotEquals(objeto1, new Objeto("Y"));
        assertNotEquals(objeto1, null);
        assertTrue(objeto1.toString().contains("X")); } { Inventario inventario1 = new Inventario("X"), inventario2 = new Inventario("X");
        assertEquals(inventario1, inventario2);
        assertEquals(inventario1.hashCode(), inventario2.hashCode());
        assertNotEquals(inventario1, new Inventario("Y"));
        assertNotEquals(inventario1, null);
        assertTrue(inventario1.toString().contains("X")); } { Aventurero aventurero1 = new Aventurero("X"), aventurero2 = new Aventurero("X");
        assertEquals(aventurero1, aventurero2);
        assertEquals(aventurero1.hashCode(), aventurero2.hashCode());
        assertNotEquals(aventurero1, new Aventurero("Y"));
        assertNotEquals(aventurero1, null);
        assertTrue(aventurero1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Inventario inventario = new Inventario();
        Objeto objeto = new Objeto("A");
        assertTrue(inventario.agregar(objeto));
        assertSame(objeto, inventario.buscar("A"));
    }
    @Test
    void estadoTest() throws Exception {
        Inventario inventario = new Inventario();
        inventario.agregar(new Objeto("A"));
        assertFalse(inventario.agregar(new Objeto("A")));
        assertEquals(1, inventario.contar());
    }
    @Test
    void limitesTest() throws Exception {
        Inventario inventario = new Inventario(); for(int indice = 0;indice<3;indice++)assertTrue(inventario.agregar(new Objeto("O"+indice)));
        assertFalse(inventario.agregar(new Objeto("X")));
        assertTrue(inventario.eliminar("O1"));
        assertTrue(inventario.agregar(new Objeto("X")));
    }
    @Test
    void colaboracionTest() throws Exception {
        Inventario inventario = new Inventario();
        Aventurero aventurero = new Aventurero("A", inventario);
        assertSame(inventario, aventurero.getInventario());
        assertTrue(aventurero.recoger(new Objeto("G")));
        assertEquals(1, inventario.contar());
    }
    @Test
    void integracionTest() throws Exception {
        Objeto[] objetoArray = new Objeto[3];
        Inventario inventario = new Inventario("I", objetoArray); objetoArray[0] = new Objeto();
        inventario.getElementos()[0] = new Objeto();
        assertEquals(0, inventario.contar());
    }
}
