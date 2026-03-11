package soluciones.ejercicio28.test;

import org.junit.Before;
import org.junit.Test;
import soluciones.ejercicio28.Matricula;

import static org.junit.Assert.*;
public class MatriculaTest {
    @Test
    public void test1(){
        Matricula matricula1=new Matricula("Juan","Base de datos");
        Matricula matricula2=new Matricula("Iniesta","Sistemas");
        Matricula matricula3=new Matricula("Jóse","Lenguajes");
        assertEquals(4,Matricula.siguienteNúmeroMatricula);
        assertEquals(4,Matricula.siguienteNúmeroMatricula);
        assertEquals(4,Matricula.siguienteNúmeroMatricula);
    }
}