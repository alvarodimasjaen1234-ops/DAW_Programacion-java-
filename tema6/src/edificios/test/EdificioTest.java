package edificios.test;

import edificios.CasaRural;
import edificios.Rascacielos;
import org.junit.Test;

import static org.junit.Assert.*;

public class EdificioTest {
    @Test
    public void test1(){
        Rascacielos r = new Rascacielos("Calle Albondón S/N", 90);
        assertEquals(280,r.getAltura());
    }
    @Test(expected=java.lang.IllegalArgumentException.class)
    public void test2(){
        CasaRural c = new CasaRural("Calle Granada");
        assertEquals(3,c.getNumeroPlantas());
        for(int i=0; i<7; i++){
            c.añadirCliente("Persona" + (i+1));
        }
    }

}