package soluciones.ejercicio11.test;

import org.junit.Test;
import soluciones.ejercicio11.DNI;
import soluciones.ejercicio11.Oficina;
import soluciones.ejercicio11.Persona;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;

public class OficinaTest {
    @Test
    public void test1(){
        Oficina oficina = new Oficina("HP");
        assertEquals("HP", oficina.nombre);
        assertEquals(0,oficina.trabajadores.size());
    }
    @Test
    public void test2(){
        Oficina oficina1 = new Oficina("HP",0);
        Oficina oficina2 = new Oficina("HP",1);
        Oficina oficina3 = new Oficina("HP",2);
        Oficina oficina4 = new Oficina("HP",3);
        assertEquals(0,oficina1.trabajadores.size());
        assertEquals(1,oficina2.trabajadores.size());
        assertEquals(2, oficina3.trabajadores.size());
        assertEquals(3,oficina4.trabajadores.size());
    }
    @Test
    public void test3(){
        Oficina oficina = new Oficina("HP",5);
        assertEquals(0,oficina.trabajadores.size());
    }
//    @Test
//    public void test4(){
//        Oficina oficina = new Oficina("HP",3);
//        assertEquals(3,oficina.trabajadores.size());
//        int contador = 0;
//        for(Persona p: oficina.trabajadores){
//            if(p.dni.numero==22222222 && p.dni.letra=='J' && p.sueldo==1000){
//                contador++;
//            }
//            if(p.dni.numero==33333333 && p.dni.letra=='P' && p.sueldo==1200){
//                contador++;
//            }
//        }
//        assertEquals(2,contador);
//    }
    //Test ejercicio 11
//    @Test
//    public void test5(){
//        Oficina oficina = new Oficina("HP");
//        oficina.añadirEmpleado(new Persona("Antonio",new DNI("44444444M"),2000, LocalDate.of(2000,12,3)));
//        assertEquals(1,oficina.trabajadores.size());
//        Persona p = oficina.trabajadores.get(0);
//        assertEquals(44444444,p.dni.numero);
//        assertEquals('M',p.dni.letra);
//    }
}