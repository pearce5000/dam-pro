package mision08;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 08. No modificar durante la práctica. */
class CofreTest {
    private Cofre nuevo(String nombre) { return crear(Cofre.class,nombre, 50); }

    @Test
    void estadoInicial() {
        Cofre objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"monedas",50);
        estado(objeto,"abierto",false);
    }

    @Test
    void representacionDelObjeto() {
        Cofre objeto = nuevo("Alpha");
        assertEquals("Alpha | monedas: 50 | abierto: false",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Cofre objeto = nuevo("Alpha");
        assertEquals(50,llamar(objeto,"abrir"));
        assertEquals(0,llamar(objeto,"abrir"));
        estado(objeto,"abierto",true);
        estado(objeto,"monedas",50);
    }

    @Test
    void igualdadPorIdentidad() {
        Cofre objeto = nuevo("Alpha");
        Cofre otro = nuevo(new String("Alpha"));
        asignar(otro,"abierto",true);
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
        assertDoesNotThrow(() -> crear(Cofre.class,"Alpha",1));
        assertThrows(IllegalArgumentException.class, () -> crear(Cofre.class,"Alpha",0));
        
    }

    @Test
    void encapsulacion() {
        Cofre objeto = nuevo("Alpha");
        privado(objeto,"nombre",true);
        privado(objeto,"monedas",false);
        privado(objeto,"abierto",false);
    }

}
