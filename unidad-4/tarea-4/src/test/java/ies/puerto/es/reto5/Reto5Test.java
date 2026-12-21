package ies.puerto.es.reto5;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Reto5Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Producto.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Producto.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Producto.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Producto.class.getDeclaredField("nombre").getModifiers()));
        assertEquals(String.class, Producto.class.getDeclaredField("nombre").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Producto.class.getDeclaredField("precio").getModifiers()));
        assertEquals(int.class, Producto.class.getDeclaredField("precio").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Producto.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Monedero.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Monedero.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Monedero.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Monedero.class.getDeclaredField("saldo").getModifiers()));
        assertEquals(int.class, Monedero.class.getDeclaredField("saldo").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Monedero.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Jugador.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Jugador.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Jugador.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Jugador.class.getDeclaredField("nombre").getModifiers()));
        assertEquals(String.class, Jugador.class.getDeclaredField("nombre").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Jugador.class.getDeclaredField("monedero").getModifiers()));
        assertEquals(Monedero.class, Jugador.class.getDeclaredField("monedero").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Jugador.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Reto5.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Producto producto1 = new Producto(), producto2 = new Producto();
        assertNotNull(producto1.getIdentificador());
        assertFalse(producto1.getIdentificador().isBlank());
        assertNotEquals(producto1.getIdentificador(), producto2.getIdentificador());
        assertEquals("Poción", producto1.getNombre());
        assertEquals(30, producto1.getPrecio()); } { Monedero monedero1 = new Monedero(), monedero2 = new Monedero();
        assertNotNull(monedero1.getIdentificador());
        assertFalse(monedero1.getIdentificador().isBlank());
        assertNotEquals(monedero1.getIdentificador(), monedero2.getIdentificador());
        assertEquals(100, monedero1.getSaldo()); } { Jugador jugador1 = new Jugador(), jugador2 = new Jugador();
        assertNotNull(jugador1.getIdentificador());
        assertFalse(jugador1.getIdentificador().isBlank());
        assertNotEquals(jugador1.getIdentificador(), jugador2.getIdentificador());
        assertEquals("Jugador", jugador1.getNombre());
        assertNotNull(jugador1.getMonedero());
        assertNotSame(jugador1.getMonedero(), jugador2.getMonedero()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Producto producto = new Producto("X", "Poción", 30);
        assertEquals("X", producto.getIdentificador());
        assertEquals("Poción", producto.getNombre());
        assertEquals(30, producto.getPrecio()); } { Monedero monedero = new Monedero("X", 100);
        assertEquals("X", monedero.getIdentificador());
        assertEquals(100, monedero.getSaldo()); } { Jugador jugador = new Jugador("X", "Jugador", new Monedero());
        assertEquals("X", jugador.getIdentificador());
        assertEquals("Jugador", jugador.getNombre()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Producto(" "));
        assertThrows(IllegalArgumentException.class, ()->new Producto().setNombre(" "));
        assertThrows(IllegalArgumentException.class, ()->new Monedero(" "));
        assertThrows(IllegalArgumentException.class, ()->new Jugador(" "));
        assertThrows(IllegalArgumentException.class, ()->new Jugador().setNombre(" "));
        assertThrows(NullPointerException.class, ()->new Jugador("X", "Jugador", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Producto producto1 = new Producto("X"), producto2 = new Producto("X");
        assertEquals(producto1, producto2);
        assertEquals(producto1.hashCode(), producto2.hashCode());
        assertNotEquals(producto1, new Producto("Y"));
        assertNotEquals(producto1, null);
        assertTrue(producto1.toString().contains("X")); } { Monedero monedero1 = new Monedero("X"), monedero2 = new Monedero("X");
        assertEquals(monedero1, monedero2);
        assertEquals(monedero1.hashCode(), monedero2.hashCode());
        assertNotEquals(monedero1, new Monedero("Y"));
        assertNotEquals(monedero1, null);
        assertTrue(monedero1.toString().contains("X")); } { Jugador jugador1 = new Jugador("X"), jugador2 = new Jugador("X");
        assertEquals(jugador1, jugador2);
        assertEquals(jugador1.hashCode(), jugador2.hashCode());
        assertNotEquals(jugador1, new Jugador("Y"));
        assertNotEquals(jugador1, null);
        assertTrue(jugador1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Producto("P", "Poción", 0));
    }
    @Test
    void estadoTest() throws Exception {
        Monedero monedero = new Monedero("M", 30);
        assertTrue(monedero.gastar(30));
        assertEquals(0, monedero.getSaldo());
    }
    @Test
    void limitesTest() throws Exception {
        Monedero monedero = new Monedero("M", 10);
        assertFalse(monedero.gastar(11));
        assertEquals(10, monedero.getSaldo());
    }
    @Test
    void colaboracionTest() throws Exception {
        Monedero monedero = new Monedero();
        Jugador jugador = new Jugador("J", "Luz", monedero);
        assertSame(monedero, jugador.getMonedero());
        assertTrue(jugador.comprar(new Producto()));
        assertEquals(70, monedero.getSaldo());
    }
    @Test
    void integracionTest() throws Exception {
        Jugador jugador = new Jugador("J", "Luz", new Monedero("M", 10));
        assertFalse(jugador.comprar(new Producto()));
        assertEquals(10, jugador.getMonedero().getSaldo());
    }
}
