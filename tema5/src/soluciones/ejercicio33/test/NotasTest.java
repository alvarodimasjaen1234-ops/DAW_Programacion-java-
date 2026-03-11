package soluciones.ejercicio33.test;

import org.junit.Test;
import soluciones.ejercicio33.Notas;

import static org.junit.Assert.*;

public class NotasTest {
//    @Test
//    public void test1(){
//        Notas notas=new Notas();
//        notas.añadirNota(8);
//        notas.añadirNota(5);
//        notas.añadirNota(9);
//        notas.añadirNota(1);
//        notas.añadirNota(6);
//        assertEquals(9,notas.calcularNotaMaxima());
//        assertEquals(5.8,notas.calcularNotaMedia());
//    }

    @Test
    public void test2(){
        Notas notas=new Notas();
        notas.calcularNotaMaxima();
    }
}