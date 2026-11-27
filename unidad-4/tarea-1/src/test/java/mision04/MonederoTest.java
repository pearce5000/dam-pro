package mision04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 04. No modificar durante la práctica. */
class MonederoTest {
    private Monedero nuevo(String nombre) { return crear(Monedero.class,nombre); }

    @Test
    void estadoInicial() {
        Monedero objeto = nuevo("Alpha");
        estado(objeto,"propietario","Alpha");
        estado(objeto,"monedas",100);
    }

    @Test
    void representacionDelObjeto() {
        Monedero objeto = nuevo("Alpha");
        assertEquals("Alpha | Monedas: 100",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Monedero objeto = nuevo("Alpha");
        assertEquals(100,llamar(objeto,"getMonedas"));
        llamar(objeto,"ganarMonedas",50);
        assertEquals(150,llamar(objeto,"getMonedas"));
        llamar(objeto,"gastarMonedas",80);
        assertEquals(70,llamar(objeto,"getMonedas"));
        llamar(objeto,"gastarMonedas",200);
        llamar(objeto,"ganarMonedas",-50);
        llamar(objeto,"gastarMonedas",-1);
        llamar(objeto,"ganarMonedas",0);
        assertEquals(70,llamar(objeto,"getMonedas"));
    }

    @Test
    void igualdadPorIdentidad() {
        Monedero objeto = nuevo("Alpha");
        Monedero otro = nuevo(new String("Alpha"));
        asignar(otro,"monedas",7);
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
    void encapsulacion() {
        Monedero objeto = nuevo("Alpha");
        privado(objeto,"propietario",false);
        privado(objeto,"monedas",false);
    }

}
