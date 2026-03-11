package soluciones.ejercicio48.test;

import org.junit.Test;
import soluciones.ejercicio48.Restaurante;

import java.util.List;

import static org.junit.Assert.*;

public class RestauranteTest {
    @Test
    public void test1(){
        Restaurante restaurante=new Restaurante("Hlanz");
        assertEquals("Hlanz",restaurante.getNombre());
        assertEquals(5,restaurante.getPrecio("bocadillo"));
        assertEquals(15,restaurante.getPrecio("filete"));
        assertEquals(8,restaurante.getPrecio("sopa"));
        assertEquals(9,restaurante.getPrecio("ensalada"));
        assertEquals(30,restaurante.getPrecio("caviar"));
    }

    @Test
    public void test2(){
        Restaurante restaurante=new Restaurante("Hlanz");
        assertTrue(restaurante.estaDisponible("bocadillo"));
        assertTrue(restaurante.estaDisponible("filete"));
        assertTrue(restaurante.estaDisponible("sopa"));
        assertTrue(restaurante.estaDisponible("ensalada"));
        assertTrue(restaurante.estaDisponible("caviar"));
    }

    @Test(expected = java.lang.IllegalArgumentException.class)
    public void test3(){
        Restaurante restaurante=new Restaurante("Hlanz");
        int precio= restaurante.getPrecio("calamares");
        fail("no se ha lanzado la excepción esperada");
    }

    @Test
    public void test4(){
        Restaurante restaurante=new Restaurante("Hlanz");
        assertEquals(false,restaurante.estaDisponible("calamares"));
    }

    @Test
    public void test5(){
        Restaurante restaurante=new Restaurante("Hlanz");
        List<String>baratos=restaurante.getPlatosBaratos();
    }

    @Test
    public void test6(){
        Restaurante restaurante=new Restaurante("Hlanz");
        String[]consumidos={"bocadillo","filete", "caviar"};
        assertEquals(50,restaurante.getCuenta(consumidos));
    }

}