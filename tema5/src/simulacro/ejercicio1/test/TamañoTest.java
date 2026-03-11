package simulacro.ejercicio1.test;

import org.junit.Test;
import simulacro.ejercicio1.Tamaño;

import static org.junit.Assert.*;

public class TamañoTest {
    @Test
    public void test1(){
        assertEquals(Tamaño.Pequeño,Tamaño.getTamaño(800,600));
        assertEquals(Tamaño.Mediano,Tamaño.getTamaño(1024,2000));
        assertEquals(Tamaño.Grande,Tamaño.getTamaño(1920,1200));
    }

}