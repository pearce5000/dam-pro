package mision03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 03. No modificar durante la práctica. */
class JugadorTest {
    private Jugador nuevo(String nombre) { return crear(Jugador.class,nombre); }

    @Test
    void estadoInicial() {
        Jugador objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"vida",100);
    }

    @Test
    void representacionDelObjeto() {
        Jugador objeto = nuevo("Alpha");
        assertEquals("Alpha | Vida: 100",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Jugador objeto = nuevo("Alpha");
        llamar(objeto,"recibirDanio",30);
        estado(objeto,"vida",70);
        llamar(objeto,"recibirDanio",20);
        llamar(objeto,"curar",25);
        estado(objeto,"vida",75);
        salida(() -> llamar(objeto,"mostrarVida"),"Vida: 75");
    }

    @Test
    void igualdadPorIdentidad() {
        Jugador objeto = nuevo("Alpha");
        Jugador otro = nuevo(new String("Alpha"));
        asignar(otro,"vida",7);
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

}
