package tema5.ejercicio9.test;

import org.junit.Test;
import tema5.ejercicio9.MarcadorBaloncesto;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;

public class MarcadorBaloncestoTest {
    @Test
    public void test1(){
        MarcadorBaloncesto m = new MarcadorBaloncesto("Granada", 100,"Estudiantes",90, LocalDate.of(2010,10,10));
        assertEquals("Granada",m.nombreLocal);
        assertEquals("Estudiantes",m.nombreVisitante);
        assertEquals(100, m.puntosLocal);
        assertEquals(90,m.puntosVisitante);
        assertEquals(LocalDate.of(2010,10,10),m.fecha);
    }
    @Test
    public void test2(){
        MarcadorBaloncesto m = new MarcadorBaloncesto("Granada","Estudiantes");
        assertEquals("Granada",m.nombreLocal);
        assertEquals("Estudiantes",m.nombreVisitante);
        assertEquals(0, m.puntosLocal);
        assertEquals(0,m.puntosVisitante);
        assertEquals(LocalDate.now(),m.fecha);
    }
    @Test
    public void test3(){
        MarcadorBaloncesto m = new MarcadorBaloncesto("Granada","Estudiantes",LocalDate.of(2000,2,28));
        assertEquals(0, m.puntosLocal);
        assertEquals(0,m.puntosVisitante);
        assertEquals(LocalDate.of(2000,2,28),m.fecha);
    }
    @Test
    public void test4(){
        MarcadorBaloncesto marcador = new MarcadorBaloncesto("Granada",0,"Estudiantes",0,LocalDate.now());
        for(int i=0; i<5;i++){
            marcador.añadirCanasta('L',1);
        }
        for(int i=0; i<8;i++){
            marcador.añadirCanasta('L',2);
        }
        for(int i=0; i<4;i++){
            marcador.añadirCanasta('L',3);
        }
        for(int i=0; i<3;i++){
            marcador.añadirCanasta('V',1);
        }
        for(int i=0; i<10;i++){
            marcador.añadirCanasta('V',2);
        }
        marcador.añadirCanasta('V',3);
        assertEquals(33,marcador.puntosLocal);
        assertEquals(26,marcador.puntosVisitante);

    }
    @Test
    public void test5(){
        MarcadorBaloncesto marcador = new MarcadorBaloncesto("Granada",100,"Estudiantes",80,LocalDate.now());
        marcador.reset();
        assertEquals(0,marcador.puntosLocal);
        assertEquals(0,marcador.puntosVisitante);
    }
    @Test
    public void test6(){
        MarcadorBaloncesto marcador = new MarcadorBaloncesto("Granada",10,"Estudiantes",12,LocalDate.now());
        marcador.añadirCanasta('L',4);
        assertEquals(10,marcador.puntosLocal);
        assertEquals(12,marcador.puntosVisitante);
    }
}