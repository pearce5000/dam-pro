package mision01;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static apoyo.Verificacion.*;

/** Pruebas de la misión 01. No modificar durante la práctica. */
class PersonajeTest {
    private Personaje nuevo(String nombre) { Personaje objeto = crear(Personaje.class); asignar(objeto,"nombre",nombre); asignar(objeto,"nivel",1); asignar(objeto,"vida",100); return objeto; }

    @Test
    void estadoInicial() {
        Personaje objeto = nuevo("Alpha");
        estado(objeto,"nombre","Alpha");
        estado(objeto,"nivel",1);
        estado(objeto,"vida",100);
    }

    @Test
    void representacionDelObjeto() {
        Personaje objeto = nuevo("Alpha");
        assertEquals("Alpha | Nivel: 1 | Vida: 100",objeto.toString());
    }

    @Test
    void reglasDeLaMision() {
        Personaje objeto = nuevo("Alpha");
        Personaje otro = nuevo("Beta");
        asignar(objeto,"vida",70);
        estado(otro,"vida",100);
    }

    @Test
    void igualdadPorIdentidad() {
        Personaje objeto = nuevo("Alpha");
        Personaje otro = nuevo(new String("Alpha"));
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

}
