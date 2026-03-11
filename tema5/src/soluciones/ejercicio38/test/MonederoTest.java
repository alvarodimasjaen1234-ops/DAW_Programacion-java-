package soluciones.ejercicio38.test;

import org.junit.Test;
import soluciones.ejercicio38.Monedero;

import static org.junit.Assert.*;

public class MonederoTest {
    @Test
    public void test1(){
        Monedero monedero=new Monedero();

        assertEquals(true,monedero.añadirDinero(50));
        assertEquals(50.0,monedero.getDineroTotal(),0.001);

        assertEquals(true,monedero.retirarDinero(30));
        assertEquals(20.0,monedero.getDineroTotal(),0.001);

        assertEquals(false,monedero.retirarDinero(400));
        assertEquals(20.0,monedero.getDineroTotal(),0.001);
    }

    @Test
    public void test2(){
        Monedero monedero=new Monedero();

        monedero.añadirDinero(50);
        assertEquals(50.0,monedero.getDineroTotal(),0.001);
        assertEquals(false,monedero.añadirDinero(2000));
        assertEquals(50.0,monedero.getDineroTotal(),0.001);
        assertEquals(true,monedero.añadirDinero(950));
        assertEquals(1000.0,monedero.getDineroTotal(),0.001);
        assertEquals(false,monedero.añadirDinero(1));
        assertEquals(1000.0,monedero.getDineroTotal(),0.001);
    }

}