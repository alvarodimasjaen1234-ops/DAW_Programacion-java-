package com.animales.test;

import com.animales.Perro;
import org.junit.Test;

import java.awt.*;
import java.io.IOException;

import static org.junit.Assert.*;

public class PerroTest {
    @Test
    public void test1(){
        Perro perro1=new Perro("Tim",8,"Pastor Alemán");
        assertEquals("Tim",perro1.getNombre());
        assertEquals(8,perro1.getEdad());
        assertEquals("Pastor Alemán",perro1.getRaza());
        assertEquals(new Point(0,0),perro1.getPosición());
        assertTrue(perro1.getHambriento());
    }

    @Test
    public void test2(){
        Perro perro2=new Perro("Tim",5,"San Bernardo");
        assertEquals("Tim",perro2.getNombre());
        perro2.setNombre("Tom");
        assertEquals("Tom",perro2.getNombre());
    }

    @Test(expected = java.lang.IllegalArgumentException.class)
    public void test3(){
        Perro perro=new Perro("Tim", 5 ,"Bulldog");
        perro.setEdad(-8);
        fail("No ha saltado la excepción esperada");
    }

    @Test
    public void test4(){
        Perro perro=new Perro("Tim",5,"Pastor Alemán");
        //me aseguro de que el perro tenga hambre
        perro.setHambriento(true);
        try {
            perro.comer();
            assertEquals(false,perro.getHambriento());
        } catch (IOException e) {
            fail("Ha saltado una excepción que no se esperaba");
        }
    }

    @Test(expected = java.io.IOException.class)
    public void test5()throws IOException{
        Perro perro=new Perro("Tim",4,"Bulldog");
        perro.setHambriento(false);
        perro.comer();
        //compruebo que después de comer el perro ya no tiene hambre
        fail("No ha lanzado la excepción esperada");
    }
}