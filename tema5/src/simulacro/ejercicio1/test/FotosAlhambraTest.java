package simulacro.ejercicio1.test;

import org.junit.Test;
import simulacro.ejercicio1.FotosAlhambra;

import static org.junit.Assert.*;

public class FotosAlhambraTest {
    @Test
    public void test1(){
        FotosAlhambra fotosAlhambra = new FotosAlhambra();
        assertEquals(2,fotosAlhambra.getNumeroFotos());
        assertTrue(fotosAlhambra.existeFoto("ALHAMBRA_COLOR"));
        assertTrue(fotosAlhambra.existeFoto("ALHAMBRA_BN"));
    }

}