package mision05;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 05. No modificar durante la práctica. */
class PerfilJugadorTest {
    private PerfilJugador nuevo(String nombre) { return crear(PerfilJugador.class,nombre); }

    @Test
    void estadoInicial() {
        PerfilJugador objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"nivel",1);
        estado(objeto,"experiencia",0);
    }

    @Test
    void representacionDelObjeto() {
        PerfilJugador objeto = nuevo("Alpha");
        assertEquals("Alpha | Nivel: 1 | XP: 0",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        PerfilJugador objeto = nuevo("Alpha");
        llamar(objeto,"subirNivel");
        estado(objeto,"nivel",1);
        llamar(objeto,"ganarExperiencia",40);
        llamar(objeto,"subirNivel");
        estado(objeto,"experiencia",40);
        llamar(objeto,"ganarExperiencia",60);
        llamar(objeto,"subirNivel");
        estado(objeto,"nivel",2);
        estado(objeto,"experiencia",0);
        llamar(objeto,"ganarExperiencia",-10);
        estado(objeto,"experiencia",0);
        salida(() -> llamar(objeto,"mostrarPerfil"),"Alpha | Nivel: 2 | XP: 0");
    }

    @Test
    void igualdadPorIdentidad() {
        PerfilJugador objeto = nuevo("Alpha");
        PerfilJugador otro = nuevo(new String("Alpha"));
        asignar(otro,"experiencia",7);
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
        PerfilJugador objeto = nuevo("Alpha");
        privado(objeto,"nombre",false);
        privado(objeto,"nivel",false);
        privado(objeto,"experiencia",false);
    }

}
