package ies.puerto.es.desafio8;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Desafio8Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Jugador.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Jugador.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Jugador.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Jugador.class.getDeclaredField("puntos").getModifiers()));
        assertEquals(int.class, Jugador.class.getDeclaredField("puntos").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Jugador.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Equipo.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Equipo.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Equipo.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Equipo.class.getDeclaredField("elementos").getModifiers()));
        assertEquals(Jugador[].class, Equipo.class.getDeclaredField("elementos").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Equipo.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Desafio8.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Jugador jugador1 = new Jugador(), jugador2 = new Jugador();
        assertNotNull(jugador1.getIdentificador());
        assertFalse(jugador1.getIdentificador().isBlank());
        assertNotEquals(jugador1.getIdentificador(), jugador2.getIdentificador());
        assertEquals(0, jugador1.getPuntos()); } { Equipo equipo1 = new Equipo(), equipo2 = new Equipo();
        assertNotNull(equipo1.getIdentificador());
        assertFalse(equipo1.getIdentificador().isBlank());
        assertNotEquals(equipo1.getIdentificador(), equipo2.getIdentificador());
        assertEquals(3, equipo1.getElementos().length); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Jugador jugador = new Jugador("X", 0);
        assertEquals("X", jugador.getIdentificador());
        assertEquals(0, jugador.getPuntos()); } { Equipo equipo = new Equipo("X", new Jugador[3]);
        assertEquals("X", equipo.getIdentificador()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Jugador(" "));
        assertThrows(IllegalArgumentException.class, ()->new Equipo(" "));
        assertThrows(NullPointerException.class, ()->new Equipo("X", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Jugador jugador1 = new Jugador("X"), jugador2 = new Jugador("X");
        assertEquals(jugador1, jugador2);
        assertEquals(jugador1.hashCode(), jugador2.hashCode());
        assertNotEquals(jugador1, new Jugador("Y"));
        assertNotEquals(jugador1, null);
        assertTrue(jugador1.toString().contains("X")); } { Equipo equipo1 = new Equipo("X"), equipo2 = new Equipo("X");
        assertEquals(equipo1, equipo2);
        assertEquals(equipo1.hashCode(), equipo2.hashCode());
        assertNotEquals(equipo1, new Equipo("Y"));
        assertNotEquals(equipo1, null);
        assertTrue(equipo1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Jugador jugador = new Jugador("J", 5);
        jugador.sumar(10);
        assertEquals(15, jugador.getPuntos());
    }
    @Test
    void estadoTest() throws Exception {
        Equipo equipo = new Equipo();
        assertNull(equipo.mejorJugador());
        assertEquals(0L, equipo.totalPuntos());
    }
    @Test
    void limitesTest() throws Exception {
        Equipo equipo = new Equipo();
        equipo.agregar(new Jugador("A", 10));
        assertFalse(equipo.agregar(new Jugador("A", 20)));
        assertEquals(1, equipo.contar());
    }
    @Test
    void colaboracionTest() throws Exception {
        Equipo equipo = new Equipo();
        Jugador jugador1 = new Jugador("A", 15), jugador2 = new Jugador("B", 25);
        equipo.agregar(jugador1);equipo.agregar(jugador2);
        assertSame(jugador2, equipo.mejorJugador());
        assertEquals(40L, equipo.totalPuntos());
    }
    @Test
    void integracionTest() throws Exception {
        Equipo equipo = new Equipo();
        Jugador jugador1 = new Jugador("A", 5), jugador2 = new Jugador("B", 5);equipo.agregar(jugador1);equipo.agregar(jugador2);
        assertSame(jugador1, equipo.mejorJugador());
        equipo.getElementos()[0] = null;
        assertEquals(2, equipo.contar());
        equipo.eliminar("A");
        assertSame(jugador2, equipo.mejorJugador());
    }
}
