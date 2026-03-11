package soluciones.ejercicio31.test;

import org.junit.Test;
import soluciones.ejercicio30.Altavoz;
import soluciones.ejercicio31.EquipoMusica;

import static org.junit.Assert.*;

public class EquipoMusicaTest {
    @Test
    public void test1(){
        EquipoMusica equipoMusica=new EquipoMusica(5);

        for (int i = 0; i < 5; i++) {
            Altavoz altavoz= equipoMusica.getAltavoz(i);

            assertEquals(0,altavoz.getVolumen());
        }
    }

//    @Test
//    public void test2(){
//        EquipoMusica equipoMusica=new EquipoMusica(10);
//        if (Altavoz.VOL_MAX % 2 == 0) {
//
//        }else {}
//
//    }

}