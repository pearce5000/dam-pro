package mision09;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 09. No modificar durante la práctica. */
class MonturaTest {
    private Montura nuevo(String nombre) { return crear(Montura.class,nombre, 60); }

    @Test
    void estadoInicial() {
        Montura objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"energia",60);
    }

    @Test
    void representacionDelObjeto() {
        Montura objeto = nuevo("Alpha");
        assertEquals("Alpha | energia: 60",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Montura objeto = nuevo("Alpha");
        assertEquals(true,llamar(objeto,"viajar"));
        assertEquals(true,llamar(objeto,"viajar"));
        assertEquals(false,llamar(objeto,"viajar"));
        estado(objeto,"energia",0);
        Montura otra = crear(Montura.class,"Beta",29);
        assertEquals(false,llamar(otra,"viajar"));
        estado(otra,"energia",29);
    }

    @Test
    void igualdadPorIdentidad() {
        Montura objeto = nuevo("Alpha");
        Montura otro = nuevo(new String("Alpha"));
        asignar(otro,"energia",7);
        assertNotSame(objeto,otro);
        assertEquals(objeto,objeto);
        assertEquals(objeto,otro);
        assertEquals(otro,objeto);
        assertNotEquals(objeto,nuevo("Beta"));
        assertFalse(objeto.equals(null));
        assertFalse(objeto.equals("Alpha"));
        assertEquals(objeto.hashCode(),otro.hashCode());
    }

    @Test
    void rechazaIdentificadorInvalido() {
        assertThrows(IllegalArgumentException.class, () -> nuevo(null));
        assertThrows(IllegalArgumentException.class, () -> nuevo(""));
        assertThrows(IllegalArgumentException.class, () -> nuevo("   "));
    }

    @Test
    void limitesDelConstructor() {
        assertDoesNotThrow(() -> crear(Montura.class,"Alpha",0));
        assertThrows(IllegalArgumentException.class, () -> crear(Montura.class,"Alpha",-1));
        assertDoesNotThrow(() -> crear(Montura.class,"Alpha",100));
        assertThrows(IllegalArgumentException.class, () -> crear(Montura.class,"Alpha",101));
    }

    @Test
    void encapsulacion() {
        Montura objeto = nuevo("Alpha");
        privado(objeto,"nombre",true);
        privado(objeto,"energia",false);
    }

}
