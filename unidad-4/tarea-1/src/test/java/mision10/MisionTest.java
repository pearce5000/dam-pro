package mision10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 10. No modificar durante la práctica. */
class MisionTest {
    private Mision nuevo(String nombre) { return crear(Mision.class,nombre, 100); }

    @Test
    void estadoInicial() {
        Mision objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"recompensa",100);
        estado(objeto,"completada",false);
    }

    @Test
    void representacionDelObjeto() {
        Mision objeto = nuevo("Alpha");
        assertEquals("Alpha | recompensa: 100 | completada: false",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Mision objeto = nuevo("Alpha");
        assertEquals(100,llamar(objeto,"completar"));
        assertEquals(0,llamar(objeto,"completar"));
        estado(objeto,"completada",true);
        estado(objeto,"recompensa",100);
    }

    @Test
    void igualdadPorIdentidad() {
        Mision objeto = nuevo("Alpha");
        Mision otro = nuevo(new String("Alpha"));
        asignar(otro,"completada",true);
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
        assertDoesNotThrow(() -> crear(Mision.class,"Alpha",1));
        assertThrows(IllegalArgumentException.class, () -> crear(Mision.class,"Alpha",0));
        
    }

    @Test
    void encapsulacion() {
        Mision objeto = nuevo("Alpha");
        privado(objeto,"nombre",true);
        privado(objeto,"recompensa",false);
        privado(objeto,"completada",false);
    }

}
