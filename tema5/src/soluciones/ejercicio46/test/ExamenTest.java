package soluciones.ejercicio46.test;

import org.junit.Test;
import soluciones.ejercicio46.Examen;

import java.util.List;

import static org.junit.Assert.*;

public class ExamenTest {
    @Test
    public void test1(){
        Examen examen=new Examen();
        examen.añadirNota("Antonio",6);
        assertEquals(6,examen.getNota("Antonio"),0.1);
    }
    @Test
    public void test2(){
        Examen examen=new Examen();
        examen.añadirNota("Alicia",10);
        examen.añadirNota("Alejandro",0);
        examen.añadirNota("Juan Antonio",5);
        assertEquals(5,examen.getNotaMedia(),0.1);
        assertEquals(true,examen.mediaAprobado());
    }
    @Test (expected = java.lang.IllegalArgumentException.class)
    public void test3(){
        Examen examen=new Examen();
        examen.añadirNota("Antonio",-20);
        fail("No se ha lanzado la excepción");
    }
    @Test
    public void test4(){
        Examen examen=new Examen();
        examen.añadirNota("Armando",3);
        examen.añadirNota("Matias",4.9);
        examen.añadirNota("Rigoberto",2);
        assertEquals(false,examen.mediaAprobado());
    }
    @Test
    public void test5(){
        Examen examen=new Examen();
        examen.añadirNota("Juan Antonio",6);
        examen.añadirNota("Jose Antonio",4);
        examen.añadirNota("Oscar",7);
        assertEquals(List.of("Juan Antonio", "Oscar"),examen.getAprobados());
    }
    @Test(expected = java.lang.IllegalArgumentException.class)
    public void test6(){
        Examen examen=new Examen();
        double notaMedia= examen.getNotaMedia();
        fail("No se ha lanzado ninguna excepcion");
    }


}