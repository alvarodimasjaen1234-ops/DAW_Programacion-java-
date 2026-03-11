package tema5.ejercicio3.test;

import org.junit.Test;
import tema5.ejercicio3.MarcadorBaloncesto;

import java.time.LocalDate;

import static org.junit.Assert.*;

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
}