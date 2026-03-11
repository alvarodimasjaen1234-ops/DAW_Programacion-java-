package tema5.ejercicio6.test;

import org.junit.Test;
import tema5.ejercicio6.Punto;

import java.awt.*;

import static org.junit.Assert.*;

public class PuntoTest {
    @Test
    public void test1(){
        Punto punto = new Punto(120,90);
        assertEquals(120,punto.x);
        assertEquals(90,punto.y);
    }
    @Test
    public void test2(){
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension dimension = toolkit.getScreenSize();
        Punto punto = new Punto(-200,100000);
        assertEquals(dimension.width,punto.x);
        assertEquals(dimension.height,punto.y);
    }
    @Test
    public void test3(){
        Punto punto = new Punto(new Punto(120,90));
        assertEquals(60,punto.x);
        assertEquals(45,punto.y);
    }
    @Test
    public void test4(){
        Punto punto = new Punto(45.0,100);
        assertEquals(70,punto.x);
        assertEquals(70,punto.y);
    }

}