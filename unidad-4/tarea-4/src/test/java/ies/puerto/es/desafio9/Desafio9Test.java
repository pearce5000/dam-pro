package ies.puerto.es.desafio9;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Desafio9Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Marcador.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Marcador.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Marcador.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Marcador.class.getDeclaredField("puntos").getModifiers()));
        assertEquals(int.class, Marcador.class.getDeclaredField("puntos").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Marcador.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Partida.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Partida.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Partida.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Partida.class.getDeclaredField("marcador").getModifiers()));
        assertEquals(Marcador.class, Partida.class.getDeclaredField("marcador").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Partida.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Torneo.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Torneo.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Torneo.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Torneo.class.getDeclaredField("elementos").getModifiers()));
        assertEquals(Partida[].class, Torneo.class.getDeclaredField("elementos").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Torneo.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Desafio9.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Marcador marcador1 = new Marcador(), marcador2 = new Marcador();
        assertNotNull(marcador1.getIdentificador());
        assertFalse(marcador1.getIdentificador().isBlank());
        assertNotEquals(marcador1.getIdentificador(), marcador2.getIdentificador());
        assertEquals(0, marcador1.getPuntos()); } { Partida partida1 = new Partida(), partida2 = new Partida();
        assertNotNull(partida1.getIdentificador());
        assertFalse(partida1.getIdentificador().isBlank());
        assertNotEquals(partida1.getIdentificador(), partida2.getIdentificador());
        assertNotNull(partida1.getMarcador());
        assertNotSame(partida1.getMarcador(), partida2.getMarcador()); } { Torneo torneo1 = new Torneo(), torneo2 = new Torneo();
        assertNotNull(torneo1.getIdentificador());
        assertFalse(torneo1.getIdentificador().isBlank());
        assertNotEquals(torneo1.getIdentificador(), torneo2.getIdentificador());
        assertEquals(3, torneo1.getElementos().length); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Marcador marcador = new Marcador("X", 0);
        assertEquals("X", marcador.getIdentificador());
        assertEquals(0, marcador.getPuntos()); } { Partida partida = new Partida("X", new Marcador());
        assertEquals("X", partida.getIdentificador()); } { Torneo torneo = new Torneo("X", new Partida[3]);
        assertEquals("X", torneo.getIdentificador()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Marcador(" "));
        assertThrows(IllegalArgumentException.class, ()->new Partida(" "));
        assertThrows(NullPointerException.class, ()->new Partida("X", null));
        assertThrows(IllegalArgumentException.class, ()->new Torneo(" "));
        assertThrows(NullPointerException.class, ()->new Torneo("X", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Marcador marcador1 = new Marcador("X"), marcador2 = new Marcador("X");
        assertEquals(marcador1, marcador2);
        assertEquals(marcador1.hashCode(), marcador2.hashCode());
        assertNotEquals(marcador1, new Marcador("Y"));
        assertNotEquals(marcador1, null);
        assertTrue(marcador1.toString().contains("X")); } { Partida partida1 = new Partida("X"), partida2 = new Partida("X");
        assertEquals(partida1, partida2);
        assertEquals(partida1.hashCode(), partida2.hashCode());
        assertNotEquals(partida1, new Partida("Y"));
        assertNotEquals(partida1, null);
        assertTrue(partida1.toString().contains("X")); } { Torneo torneo1 = new Torneo("X"), torneo2 = new Torneo("X");
        assertEquals(torneo1, torneo2);
        assertEquals(torneo1.hashCode(), torneo2.hashCode());
        assertNotEquals(torneo1, new Torneo("Y"));
        assertNotEquals(torneo1, null);
        assertTrue(torneo1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        assertEquals("000025", Marcador.formatear(25));
        assertThrows(IllegalArgumentException.class, ()->Marcador.formatear(-1));
    }
    @Test
    void estadoTest() throws Exception {
        Marcador marcador = new Marcador();
        Partida partida = new Partida("P", marcador);
        assertSame(marcador, partida.getMarcador());
        partida.sumar(25);
        assertEquals(25, marcador.getPuntos());
    }
    @Test
    void limitesTest() throws Exception {
        Torneo torneo = new Torneo();
        assertEquals(0.0, torneo.media());
        assertEquals(0, torneo.maximo());
    }
    @Test
    void colaboracionTest() throws Exception {
        Torneo torneo = new Torneo();
        torneo.agregar(new Partida("A", new Marcador("M1", 100)));
        torneo.agregar(new Partida("B", new Marcador("M2", 250)));
        assertEquals(350L, torneo.totalPuntos());
        assertEquals(250, torneo.maximo());
        assertEquals(175.0, torneo.media());
    }
    @Test
    void integracionTest() throws Exception {
        Torneo torneo = new Torneo();
        torneo.agregar(new Partida("A"));
        assertFalse(torneo.agregar(new Partida("A")));
        assertTrue(torneo.eliminar("A"));
        assertEquals(0, torneo.contar());
    }
}
