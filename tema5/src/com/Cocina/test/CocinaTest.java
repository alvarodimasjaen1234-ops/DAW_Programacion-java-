package com.Cocina.test;

import com.Cocina.Cocina;
import com.Cocina.Electrodomestico;
import org.junit.Test;

import java.io.IOException;

import static org.junit.Assert.*;

public class CocinaTest {
    @Test
    public void test1(){
        Cocina cocina=new Cocina(500);
        try {
            cocina.añadirElectrodomestico("Frigorífico","LG");
        } catch (IOException e) {
            fail("No debería haber saltado una excepción");
        }
    }
    @Test (expected = java.io.IOException.class)
    public void test2()throws IOException{
        Cocina cocina=new Cocina(500);
        cocina.añadirElectrodomestico("Frigorífico","LG");
        cocina.añadirElectrodomestico("Frigorífico","LG");
        fail("No ha saltado la excepción esperada");

    }

}