package tema5.ejercicio7.test;

import org.junit.Test;
import tema5.ejercicio7.DNI;

import static org.junit.Assert.assertEquals;

public class DNITest {
    @Test
    public void test1(){
        DNI dni = new DNI(12345678,'Z');
        assertEquals(12345678,dni.numero);
        assertEquals('Z',dni.letra);
    }

    @Test
    public void test2(){
        DNI dni = new DNI("12345678X");
        assertEquals(12345678,dni.numero);
        assertEquals('X',dni.letra);
    }

}