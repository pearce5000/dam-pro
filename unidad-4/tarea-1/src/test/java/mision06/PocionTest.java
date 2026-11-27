package mision06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 06. No modificar durante la práctica. */
class PocionTest {
    private Pocion nuevo(String nombre) { return crear(Pocion.class,nombre, 3); }

    @Test
    void estadoInicial() {
        Pocion objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"dosis",3);
    }

    @Test
    void representacionDelObjeto() {
        Pocion objeto = nuevo("Alpha");
        assertEquals("Alpha | dosis: 3",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Pocion objeto = nuevo("Alpha");
        assertEquals(25,llamar(objeto,"beber"));
        assertEquals(25,llamar(objeto,"beber"));
        assertEquals(25,llamar(objeto,"beber"));
        assertEquals(0,llamar(objeto,"beber"));
        estado(objeto,"dosis",0);
    }

    @Test
    void igualdadPorIdentidad() {
        Pocion objeto = nuevo("Alpha");
        Pocion otro = nuevo(new String("Alpha"));
        asignar(otro,"dosis",7);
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
        assertDoesNotThrow(() -> crear(Pocion.class,"Alpha",1));
        assertThrows(IllegalArgumentException.class, () -> crear(Pocion.class,"Alpha",0));
        assertDoesNotThrow(() -> crear(Pocion.class,"Alpha",5));
        assertThrows(IllegalArgumentException.class, () -> crear(Pocion.class,"Alpha",6));
    }

    @Test
    void encapsulacion() {
        Pocion objeto = nuevo("Alpha");
        privado(objeto,"nombre",true);
        privado(objeto,"dosis",false);
    }

}
