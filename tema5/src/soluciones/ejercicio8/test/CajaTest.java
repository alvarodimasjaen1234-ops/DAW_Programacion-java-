package tema5.ejercicio8.test;

import org.junit.Test;
import tema5.ejercicio8.Caja;

import static org.junit.Assert.assertEquals;

public class CajaTest {
    @Test
    public void test1(){
        Caja caja = new Caja("Hola amigos");
        assertEquals("Hola amigos", caja.mensaje);
        assertEquals(false,caja.abierto);
    }
    @Test
    public void test2(){
        Caja caja = new Caja(true, "Adiós amigos");
        assertEquals(true,caja.abierto);
        assertEquals("Adiós amigos",caja.mensaje);
    }

    @Test
    public void test3(){
        Caja caja = new Caja();
        assertEquals(false,caja.abierto);
        assertEquals("Viva el tema 4", caja.mensaje);
    }
    //tests ejercicio 8
    @Test
    public void test4(){
        Caja caja = new Caja("Hola");
        caja.setMensaje("Adiós");
        assertEquals(false,caja.abierto);
        assertEquals("Hola",caja.mensaje);
    }
    @Test
    public void tst5(){
        Caja caja = new Caja(true,"Hola");
        caja.setMensaje("Adiós");
        assertEquals("Adiós",caja.mensaje);
        assertEquals(true,caja.abierto);
    }
    @Test
    public void test6(){
        Caja caja = new Caja("Hola");
        caja.pasarMayusculas();
        assertEquals("HOLA",caja.mensaje);
    }
}