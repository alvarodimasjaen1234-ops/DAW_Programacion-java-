package soluciones.ejercicio13.test;

import org.junit.Test;
import soluciones.ejercicio13.Caja;

import static org.junit.Assert.assertEquals;

public class CajaTest {
    @Test
    public void test1(){
        Caja caja = new Caja("Hola amigos");
        assertEquals(false,caja.esAbierta());
        assertEquals(null, caja.getMensaje());
    }
    @Test
    public void test2(){
        Caja caja = new Caja(true, "Adiós amigos");
        assertEquals(true,caja.esAbierta());
        assertEquals("Adiós amigos",caja.getMensaje());
    }

    @Test
    public void test3(){
        Caja caja = new Caja();
        assertEquals(false,caja.esAbierta());
        assertEquals(null, caja.getMensaje());
    }

    @Test
    public void test4(){
        Caja caja=new Caja("Hola");
        caja.abrir();
        assertEquals("Hola",caja.getMensaje());
    }

}