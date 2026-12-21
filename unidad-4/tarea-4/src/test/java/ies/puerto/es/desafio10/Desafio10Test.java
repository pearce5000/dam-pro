package ies.puerto.es.desafio10;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Desafio10Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Motor.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Motor.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Motor.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Motor.class.getDeclaredField("encendido").getModifiers()));
        assertEquals(boolean.class, Motor.class.getDeclaredField("encendido").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Motor.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Deposito.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Deposito.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Deposito.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Deposito.class.getDeclaredField("capacidad").getModifiers()));
        assertEquals(int.class, Deposito.class.getDeclaredField("capacidad").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Deposito.class.getDeclaredField("combustible").getModifiers()));
        assertEquals(int.class, Deposito.class.getDeclaredField("combustible").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Deposito.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Nave.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Nave.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("motor").getModifiers()));
        assertEquals(Motor.class, Nave.class.getDeclaredField("motor").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Nave.class.getDeclaredField("deposito").getModifiers()));
        assertEquals(Deposito.class, Nave.class.getDeclaredField("deposito").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Nave.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(EstacionEspacial.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(EstacionEspacial.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, EstacionEspacial.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(EstacionEspacial.class.getDeclaredField("elementos").getModifiers()));
        assertEquals(Nave[].class, EstacionEspacial.class.getDeclaredField("elementos").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(EstacionEspacial.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Desafio10.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Motor motor1 = new Motor(), motor2 = new Motor();
        assertNotNull(motor1.getIdentificador());
        assertFalse(motor1.getIdentificador().isBlank());
        assertNotEquals(motor1.getIdentificador(), motor2.getIdentificador());
        assertEquals(false, motor1.getEncendido()); } { Deposito deposito1 = new Deposito(), deposito2 = new Deposito();
        assertNotNull(deposito1.getIdentificador());
        assertFalse(deposito1.getIdentificador().isBlank());
        assertNotEquals(deposito1.getIdentificador(), deposito2.getIdentificador());
        assertEquals(10, deposito1.getCapacidad());
        assertEquals(10, deposito1.getCombustible()); } { Nave nave1 = new Nave(), nave2 = new Nave();
        assertNotNull(nave1.getIdentificador());
        assertFalse(nave1.getIdentificador().isBlank());
        assertNotEquals(nave1.getIdentificador(), nave2.getIdentificador());
        assertNotNull(nave1.getMotor());
        assertNotSame(nave1.getMotor(), nave2.getMotor());
        assertNotNull(nave1.getDeposito());
        assertNotSame(nave1.getDeposito(), nave2.getDeposito()); } { EstacionEspacial estacionEspacial1 = new EstacionEspacial(), estacionEspacial2 = new EstacionEspacial();
        assertNotNull(estacionEspacial1.getIdentificador());
        assertFalse(estacionEspacial1.getIdentificador().isBlank());
        assertNotEquals(estacionEspacial1.getIdentificador(), estacionEspacial2.getIdentificador());
        assertEquals(3, estacionEspacial1.getElementos().length); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Motor motor = new Motor("X", false);
        assertEquals("X", motor.getIdentificador());
        assertEquals(false, motor.getEncendido()); } { Deposito deposito = new Deposito("X", 10, 10);
        assertEquals("X", deposito.getIdentificador());
        assertEquals(10, deposito.getCapacidad());
        assertEquals(10, deposito.getCombustible()); } { Nave nave = new Nave("X", new Motor(), new Deposito());
        assertEquals("X", nave.getIdentificador()); } { EstacionEspacial estacionEspacial = new EstacionEspacial("X", new Nave[3]);
        assertEquals("X", estacionEspacial.getIdentificador()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Motor(" "));
        assertThrows(IllegalArgumentException.class, ()->new Deposito(" "));
        assertThrows(IllegalArgumentException.class, ()->new Nave(" "));
        assertThrows(NullPointerException.class, ()->new Nave("X", null, new Deposito()));
        assertThrows(NullPointerException.class, ()->new Nave("X", new Motor(), null));
        assertThrows(IllegalArgumentException.class, ()->new EstacionEspacial(" "));
        assertThrows(NullPointerException.class, ()->new EstacionEspacial("X", null)); 
    }
    @Test
    void igualdadTest() throws Exception {
        { Motor motor1 = new Motor("X"), motor2 = new Motor("X");
        assertEquals(motor1, motor2);
        assertEquals(motor1.hashCode(), motor2.hashCode());
        assertNotEquals(motor1, new Motor("Y"));
        assertNotEquals(motor1, null);
        assertTrue(motor1.toString().contains("X")); } { Deposito deposito1 = new Deposito("X"), deposito2 = new Deposito("X");
        assertEquals(deposito1, deposito2);
        assertEquals(deposito1.hashCode(), deposito2.hashCode());
        assertNotEquals(deposito1, new Deposito("Y"));
        assertNotEquals(deposito1, null);
        assertTrue(deposito1.toString().contains("X")); } { Nave nave1 = new Nave("X"), nave2 = new Nave("X");
        assertEquals(nave1, nave2);
        assertEquals(nave1.hashCode(), nave2.hashCode());
        assertNotEquals(nave1, new Nave("Y"));
        assertNotEquals(nave1, null);
        assertTrue(nave1.toString().contains("X")); } { EstacionEspacial estacionEspacial1 = new EstacionEspacial("X"), estacionEspacial2 = new EstacionEspacial("X");
        assertEquals(estacionEspacial1, estacionEspacial2);
        assertEquals(estacionEspacial1.hashCode(), estacionEspacial2.hashCode());
        assertNotEquals(estacionEspacial1, new EstacionEspacial("Y"));
        assertNotEquals(estacionEspacial1, null);
        assertTrue(estacionEspacial1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Deposito deposito = new Deposito("D", 10, 2);
        assertFalse(deposito.consumir(3));
        assertEquals(2, deposito.getCombustible());
    }
    @Test
    void estadoTest() throws Exception {
        Nave nave = new Nave("N", new Motor(), new Deposito("D", 10, 2));
        assertFalse(nave.despegar());
        assertFalse(nave.getMotor().getEncendido());
        assertEquals(2, nave.getDeposito().getCombustible());
    }
    @Test
    void limitesTest() throws Exception {
        Nave nave = new Nave();
        assertTrue(nave.despegar());
        assertFalse(nave.despegar());
        assertEquals(7, nave.getDeposito().getCombustible());
        assertFalse(nave.repostar(3));
        nave.aterrizar();
        assertTrue(nave.repostar(3));
        assertEquals(10, nave.getDeposito().getCombustible());
    }
    @Test
    void colaboracionTest() throws Exception {
        EstacionEspacial estacionEspacial = new EstacionEspacial();
        Nave nave = new Nave("N");
        estacionEspacial.agregar(nave);
        assertSame(nave, estacionEspacial.buscar("N"));
        assertTrue(estacionEspacial.autorizarDespegue("N"));
        assertEquals(7, nave.getDeposito().getCombustible());
    }
    @Test
    void integracionTest() throws Exception {
        EstacionEspacial estacionEspacial = new EstacionEspacial();
        assertFalse(estacionEspacial.autorizarDespegue("X")); for(int indice = 0;indice<3;indice++)assertTrue(estacionEspacial.agregar(new Nave("N"+indice)));
        assertFalse(estacionEspacial.agregar(new Nave("N3")));
        assertTrue(estacionEspacial.repostar("N0", 2));
        assertThrows(IllegalArgumentException.class, ()->estacionEspacial.repostar("X", 0));
    }
}
