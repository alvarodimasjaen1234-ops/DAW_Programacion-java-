package soluciones.ejercicio38.test;

import org.junit.Test;
import soluciones.ejercicio38.Banco;

import static org.junit.Assert.*;

public class BancoTest {
    @Test
    public void test1(){
        Banco banco=new Banco();
        assertEquals(true,banco.añadirDinero(1000));
        assertEquals(1000.0,banco.getDineroTotal(), 0.001);

        assertEquals(true,banco.retirarDinero(200));
        assertEquals(800.0,banco.getDineroTotal(),0.001);

        assertEquals(false,banco.retirarDinero(4000));
        assertEquals(800.0,banco.getDineroTotal(),0.001);
    }

    @Test
    public void test2(){
        Banco banco=new Banco();
        assertEquals(false,banco.tieneDinero());
    }

    @Test
    public void test3(){
        Banco banco1=new Banco();
        Banco banco2=new Banco();

        banco1.añadirDinero(7000);
        banco2.añadirDinero(5000);

        assertTrue(banco1.transferirHacia(banco2,2500));

        assertEquals(4500.0,banco1.getDineroTotal(),0.001);
        assertEquals(7500.0,banco2.getDineroTotal(),0.001);
    }

    @Test
    public void test4(){
        Banco banco1=new Banco();
        Banco banco2=new Banco();

        banco1.añadirDinero(7000);
        banco2.añadirDinero(5000);

        assertTrue(banco2.transferirDesde(banco1,2500));

        assertEquals(4500.0,banco1.getDineroTotal(),0.001);
        assertEquals(7500.0,banco2.getDineroTotal(),0.001);
    }

    //preguntar si esta mal
//    @Test
//    public void test5(){
//        Banco banco1=new Banco();
//        Banco banco2=new Banco();
//
//        banco1.añadirDinero(7000);
//        banco2.añadirDinero(5000);
//
//        assertFalse(banco1.transferirHacia(banco2,2500));
//
//        assertEquals(2000.0,banco1.getDineroTotal(),0.001);
//        assertEquals(5000.0,banco2.getDineroTotal(),0.001);
//    }

}