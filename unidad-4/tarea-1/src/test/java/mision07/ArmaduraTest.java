package mision07;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 07. No modificar durante la práctica. */
class ArmaduraTest {
    private Armadura nuevo(String nombre) { return crear(Armadura.class,nombre, 80); }

    @Test
    void estadoInicial() {
        Armadura objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"resistencia",80);
    }

    @Test
    void representacionDelObjeto() {
        Armadura objeto = nuevo("Alpha");
        assertEquals("Alpha | resistencia: 80",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Armadura objeto = nuevo("Alpha");
        for (int esperado : new int[]{60,40,20,0,0}) assertEquals(esperado,llamar(objeto,"recibirGolpe"));
        estado(objeto,"resistencia",0);
    }

    @Test
    void igualdadPorIdentidad() {
        Armadura objeto = nuevo("Alpha");
        Armadura otro = nuevo(new String("Alpha"));
        asignar(otro,"resistencia",7);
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
        assertDoesNotThrow(() -> crear(Armadura.class,"Alpha",0));
        assertThrows(IllegalArgumentException.class, () -> crear(Armadura.class,"Alpha",-1));
        assertDoesNotThrow(() -> crear(Armadura.class,"Alpha",100));
        assertThrows(IllegalArgumentException.class, () -> crear(Armadura.class,"Alpha",101));
    }

    @Test
    void encapsulacion() {
        Armadura objeto = nuevo("Alpha");
        privado(objeto,"nombre",true);
        privado(objeto,"resistencia",false);
    }

}
