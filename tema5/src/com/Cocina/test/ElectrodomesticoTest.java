package com.Cocina.test;

import com.Cocina.Electrodomestico;
import org.junit.Test;

import static org.junit.Assert.*;

public class ElectrodomesticoTest {
    @Test
    public void test1(){
        Electrodomestico electrodomestico=new Electrodomestico("Frigorífico","LG");
        assertEquals("Frigorífico",electrodomestico.getNombre());
        assertEquals("LG",electrodomestico.getMarca());
        //comprobaríamos todos
    }
    @Test(expected =java.lang.IllegalArgumentException.class)
    public void test2(){
        Electrodomestico electrodomestico=new Electrodomestico("Frigorífico","Samsung",true,600);
        fail("No se ha lanzado la excepción esperada");
    }
}