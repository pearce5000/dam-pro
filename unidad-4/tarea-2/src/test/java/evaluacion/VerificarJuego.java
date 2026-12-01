package evaluacion;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

public final class VerificarJuego {
    private VerificarJuego() {
    }

    public static void identidad(Object primero, Object equivalente, Object distinto) {
        assertTrue(primero.equals(primero));
        assertNotSame(primero, equivalente);
        assertEquals(primero, equivalente);
        assertEquals(equivalente, primero);
        assertEquals(primero.hashCode(), equivalente.hashCode());
        assertNotEquals(primero, distinto);
        assertFalse(primero.equals(null));
        assertFalse(primero.equals("otro tipo"));
    }

    public static Object campo(Object objeto, String nombre) throws AssertionError {
        Field campo = buscarCampo(objeto.getClass(), nombre);
        try {
            campo.setAccessible(true);
            return campo.get(objeto);
        } catch (IllegalAccessException error) {
            throw new AssertionError("No se pudo leer el atributo " + nombre, error);
        }
    }

    public static void campoPrivado(Class<?> clase, String nombre, boolean identificador) {
        int modificadores = buscarCampo(clase, nombre).getModifiers();
        assertTrue(Modifier.isPrivate(modificadores), nombre + " debe ser private");
        assertFalse(Modifier.isStatic(modificadores), nombre + " debe pertenecer a la instancia");
        if (identificador) {
            assertTrue(Modifier.isFinal(modificadores), nombre + " debe ser final");
        }
    }

    private static Field buscarCampo(Class<?> clase, String nombre) {
        try {
            return clase.getDeclaredField(nombre);
        } catch (NoSuchFieldException error) {
            throw new AssertionError("Falta el atributo " + nombre, error);
        }
    }

    public static String salida(Runnable partida) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(captura);
            partida.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").strip();
    }
}
