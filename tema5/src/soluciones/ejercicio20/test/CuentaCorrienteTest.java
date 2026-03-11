package soluciones.ejercicio20.test;

import org.junit.Test;
import soluciones.ejercicio11.CuentaCorriente;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class CuentaCorrienteTest {
    @Test
    public void test1(){
        CuentaCorriente cuenta = new CuentaCorriente(1253,850);
        assertEquals(1253,cuenta.numero);
        assertEquals(850,cuenta.saldo,0.01);
    }
    @Test
    public void test2(){
        CuentaCorriente cuenta = new CuentaCorriente(1253,850);
        cuenta.añadirDinero(100);
        assertEquals(950,cuenta.saldo,0.01);
        cuenta.retirarDinero(200);
        assertEquals(750,cuenta.saldo,0.01);
        cuenta.retirarDinero(1000);
        assertEquals(750,cuenta.saldo,0.01);
    }

    @Test(expected = java.io.IOException.class)
    public void test3(){
        CuentaCorriente cuenta=new CuentaCorriente(2000);
        cuenta.retirarDinero(6000);
        fail("No ha saltado la excepción esperada");
    }
}