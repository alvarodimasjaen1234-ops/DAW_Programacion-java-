package soluciones.ejercicio29.test;

import org.junit.Test;
import soluciones.ejercicio29.BolaDragón;

import static org.junit.Assert.*;

public class BolaDragónTest {
    @Test
    public void test1(){
        BolaDragón[] bolas =new BolaDragón[7];
        for (int i = 0; i < 7; i++) {
            try {
                bolas[i]=BolaDragón.crearBolaDragón();
            }catch (Exception e){
                fail("Falla porque no se han creado las siete bolas");
            }
        }
        for (int i = 0; i < 7; i++) {
            assertEquals(i+1,bolas[i].getNumero());
        }
    }

    @Test(expected = java.lang.Exception.class)
    public void test2() throws Exception{
        BolaDragón[] bolas=new BolaDragón[8];
        for (int i = 0; i < 8; i++) {
            BolaDragón bolaDragón=BolaDragón.crearBolaDragón();
        }
        fail("No se ha lanzado la excepción");
    }

}