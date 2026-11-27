package mision02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 02. No modificar durante la práctica. */
class EspadaTest {
    private Espada nuevo(String nombre) { return crear(Espada.class,nombre, "Hierro", 25); }

    @Test
    void estadoInicial() {
        Espada objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"material","Hierro");
        estado(objeto,"danio",25);
    }

    @Test
    void representacionDelObjeto() {
        Espada objeto = nuevo("Alpha");
        assertEquals("Alpha - Hierro - 25 de daño",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Espada objeto = nuevo("Alpha");
        salida(() -> llamar(objeto,"mostrarInformacion"),"Alpha - Hierro - 25 de daño");
    }

    @Test
    void igualdadPorIdentidad() {
        Espada objeto = nuevo("Alpha");
        Espada otro = nuevo(new String("Alpha"));
        asignar(otro,"danio",7);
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
    void rechazaMaterialYDanioInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> crear(Espada.class,"Alpha",null,25));
        assertThrows(IllegalArgumentException.class, () -> crear(Espada.class,"Alpha","",25));
        assertThrows(IllegalArgumentException.class, () -> crear(Espada.class,"Alpha","   ",25));
        assertThrows(IllegalArgumentException.class, () -> crear(Espada.class,"Alpha","Hierro",0));
        assertThrows(IllegalArgumentException.class, () -> crear(Espada.class,"Alpha","Hierro",-1));
    }

}
