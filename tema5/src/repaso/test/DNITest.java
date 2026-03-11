package repaso.test;

import org.junit.Test;
import repaso.DNI;

import static org.junit.Assert.*;

public class DNITest {
    @Test
    public void test1(){
        DNI dni=new DNI(12345678,'Z');
        assertEquals(12345678,dni.número);
        assertEquals('Z',dni.letra);
    }
    @Test
    public void test2(){
        DNI dni=new DNI("12345678X");
        assertEquals(12345678,dni.número);
        assertEquals('X',dni.letra);
    }

}