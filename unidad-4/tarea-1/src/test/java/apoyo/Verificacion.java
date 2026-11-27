package apoyo;
import java.lang.reflect.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

/** Utilidades del docente: permiten probar clases todavía incompletas. */
public final class Verificacion {
    private Verificacion() {}
    private static Class<?>[] tipos(Object[] args) {
        Class<?>[] tipos = new Class<?>[args.length];
        for (int i=0; i<args.length; i++) tipos[i] = args[i] instanceof Integer ? int.class : String.class;
        return tipos;
    }
    private static RuntimeException causa(InvocationTargetException e) {
        if (e.getCause() instanceof RuntimeException) return (RuntimeException)e.getCause();
        if (e.getCause() instanceof Error) throw (Error)e.getCause();
        throw new AssertionError(e.getCause());
    }
    public static <T> T crear(Class<T> clase, Object... args) {
        try { return clase.getConstructor(tipos(args)).newInstance(args); }
        catch (InvocationTargetException e) { throw causa(e); }
        catch (ReflectiveOperationException e) { throw new AssertionError("Falta el constructor público de " + clase.getSimpleName(), e); }
    }
    public static Object llamar(Object objeto, String metodo, Object... args) {
        try { return objeto.getClass().getMethod(metodo, tipos(args)).invoke(objeto,args); }
        catch (InvocationTargetException e) { throw causa(e); }
        catch (ReflectiveOperationException e) { throw new AssertionError("Revisa el método público " + metodo, e); }
    }
    private static Field campo(Object objeto, String nombre) {
        try { Field f = objeto.getClass().getDeclaredField(nombre); f.setAccessible(true); return f; }
        catch (ReflectiveOperationException e) { throw new AssertionError("Falta el atributo " + nombre,e); }
    }
    public static void asignar(Object objeto, String nombre, Object valor) {
        try { campo(objeto,nombre).set(objeto,valor); }
        catch (IllegalAccessException e) { throw new AssertionError(e); }
    }
    public static void estado(Object objeto, String nombre, Object esperado) {
        try { assertEquals(esperado,campo(objeto,nombre).get(objeto),"Revisa el atributo " + nombre); }
        catch (IllegalAccessException e) { throw new AssertionError(e); }
    }
    public static void privado(Object objeto, String nombre, boolean inmutable) {
        int m = campo(objeto,nombre).getModifiers();
        assertTrue(Modifier.isPrivate(m),nombre + " debe ser private");
        if (inmutable) assertTrue(Modifier.isFinal(m),nombre + " debe ser final");
    }
    public static void salida(Runnable accion, String esperado) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(bytes,true,StandardCharsets.UTF_8)) {
            System.setOut(captura); accion.run();
        } finally { System.setOut(original); }
        assertEquals(esperado,bytes.toString(StandardCharsets.UTF_8).strip(),"Revisa la salida por consola");
    }
}
