package soluciones.ejercicio40.test;

import org.junit.Test;
import soluciones.ejercicio40.DepositoAguaInmutable;

import static org.junit.Assert.*;

public class DepositoAguaInmutableTest {
    @Test
    public void test1(){
        try {
            DepositoAguaInmutable depositoAguaInmutable=new DepositoAguaInmutable(50,-100);
            fail("No ha lanzado la excepción");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void test2(){
        try {
            DepositoAguaInmutable depositoAguaInmutable=new DepositoAguaInmutable(300,200);
            fail("No se ha lanzado la excepción");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void test3(){
        DepositoAguaInmutable depositoAguaInmutable=new DepositoAguaInmutable(20,500);
        assertEquals(4,depositoAguaInmutable.getPorcentaje());
    }

    @Test
    public void test4(){
        DepositoAguaInmutable depositoAguaInmutable=new DepositoAguaInmutable(400,500);
        DepositoAguaInmutable depositoAguaInmutable1= depositoAguaInmutable.añadirLitro();

        assertEquals(400,depositoAguaInmutable.capacidadActual());
        assertEquals(401,depositoAguaInmutable1.capacidadActual());

    }

}