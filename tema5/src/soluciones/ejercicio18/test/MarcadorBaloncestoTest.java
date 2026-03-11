package soluciones.ejercicio18.test;

import org.junit.Test;
import soluciones.ejercicio18.MarcadorBaloncesto;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;

public class MarcadorBaloncestoTest {
    @Test
    public void test1(){
        MarcadorBaloncesto m = new MarcadorBaloncesto("Granada", 100,"Estudiantes",90, LocalDate.of(2010,10,10));
        assertEquals("Granada",m.getNombreLocal());
        assertEquals("Estudiantes",m.getNombreVisitante());
        assertEquals(100, m.getPuntosLocal());
        assertEquals(90,m.getPuntosVisitante());
        assertEquals(LocalDate.of(2010,10,10),m.getFecha());
    }
    @Test
    public void test2(){
        MarcadorBaloncesto m = new MarcadorBaloncesto("Granada","Estudiantes");
        assertEquals("Granada",m.getNombreLocal());
        assertEquals("Estudiantes",m.getNombreVisitante());
        assertEquals(0, m.getPuntosLocal());
        assertEquals(0,m.getPuntosVisitante());
        assertEquals(LocalDate.now(),m.getFecha());
    }
    @Test
    public void test3(){
        MarcadorBaloncesto m = new MarcadorBaloncesto("Granada","Estudiantes",LocalDate.of(2000,2,28));
        assertEquals(0, m.getPuntosLocal());
        assertEquals(0,m.getPuntosVisitante());
        assertEquals(LocalDate.of(2000,2,28),m.getFecha());
    }
    @Test(expected = java.lang.IllegalArgumentException.class)
    public void test4(){
        MarcadorBaloncesto marcador = new MarcadorBaloncesto("Granada",0,"Estudiantes",0,LocalDate.now());
        for(int i=0; i<5;i++){
            marcador.añadirCanasta('X',10);
        }
        for(int i=0; i<8;i++){
            marcador.añadirCanasta('L',2);
        }
        for(int i=0; i<4;i++){
            marcador.añadirCanasta('L',3);
        }
        for(int i=0; i<3;i++){
            marcador.añadirCanasta('P',5);
        }
        for(int i=0; i<10;i++){
            marcador.añadirCanasta('V',2);
        }
        marcador.añadirCanasta('V',3);
        assertEquals(33,marcador.getPuntosLocal());
        assertEquals(26,marcador.getPuntosVisitante());

    }
    @Test
    public void test5(){
        MarcadorBaloncesto marcador = new MarcadorBaloncesto("Granada",100,"Estudiantes",80,LocalDate.now());
        marcador.reset();
        assertEquals(0,marcador.getPuntosLocal());
        assertEquals(0,marcador.getPuntosVisitante());
    }
    @Test
    public void test6(){
        MarcadorBaloncesto marcador = new MarcadorBaloncesto("Granada",10,"Estudiantes",12,LocalDate.now());
        marcador.añadirCanasta('L',4);
        assertEquals(10,marcador.getPuntosLocal());
        assertEquals(12,marcador.getPuntosVisitante());
    }
    @Test
    public void test7(){
        MarcadorBaloncesto marcador=new MarcadorBaloncesto("Granada",80,"Estudiantes",80,LocalDate.now());
        assertEquals(true,marcador.hayEmpate());
        assertEquals(false,marcador.ganaLocal());
        assertEquals(false,marcador.ganaVisitante());
    }
    @Test
    public void test8(){
        MarcadorBaloncesto marcador=new MarcadorBaloncesto("Granada",90,"Estudiantes",80,LocalDate.now());
        assertEquals(false,marcador.hayEmpate());
        assertEquals(true,marcador.ganaLocal());
        assertEquals(false,marcador.ganaVisitante());
    }
}