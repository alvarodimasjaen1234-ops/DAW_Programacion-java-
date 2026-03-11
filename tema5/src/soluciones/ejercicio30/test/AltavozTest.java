package soluciones.ejercicio30.test;

import org.junit.Test;
import soluciones.ejercicio30.Altavoz;

import static org.junit.Assert.*;

public class AltavozTest {
    @Test
    public void test1(){
        Altavoz altavoz=new Altavoz();
        assertEquals(0,altavoz.getVolumen());
        altavoz.ponerVolumenMaximo();
        assertEquals(255,altavoz.getVolumen());
    }
    @Test
    public void test2(){
        Altavoz altavoz=new Altavoz();

        try {
            altavoz.setVolumen(-28);
        }catch (IllegalArgumentException e){
            System.out.println("La excepcion ha sido realizada: " + e.getMessage());
        }
    }

    @Test
    public void test3(){
        Altavoz altavoz=new Altavoz();
        altavoz.setVolumen(127);
        assertEquals("[127] *****-----",altavoz.toString());
    }

    @Test
    public void test4(){
        Altavoz altavoz=new Altavoz();
        altavoz.setVolumen(255);
        assertEquals("[255] **********",altavoz.toString());
    }


}