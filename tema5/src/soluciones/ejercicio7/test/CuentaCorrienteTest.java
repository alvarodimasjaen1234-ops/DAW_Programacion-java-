package tema5.ejercicio7.test;

import org.junit.Test;
import tema5.ejercicio7.CuentaCorriente;

import static org.junit.Assert.*;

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
}