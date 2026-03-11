package repaso.test;

import org.junit.Test;
import repaso.MarcadorBaloncesto;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.Assert.*;

public class MarcadorBaloncestoTest {
    @Test
    public void test1(){
        MarcadorBaloncesto marcadorBaloncesto=new MarcadorBaloncesto("Granada",100, "Estudiantes",90, LocalDate.of(2010,10,10));
        assertEquals("Granada",marcadorBaloncesto.nombreLocal);
        assertEquals("Estudiantes",marcadorBaloncesto.nombreVisitante);
        assertEquals(100,marcadorBaloncesto.puntosLocal);
        assertEquals(90,marcadorBaloncesto.puntosVisitante);
        assertEquals(LocalDate.of(2010,10,10),marcadorBaloncesto.fecha);
    }
    @Test
    public void test2(){
        MarcadorBaloncesto m=new MarcadorBaloncesto("Granada","Estudiantes");
        assertEquals("Granada",m.nombreLocal);
        assertEquals("Estudiantes",m.nombreVisitante);
        assertEquals(LocalDate.now(),m.fecha);
        assertEquals(0,m.puntosLocal);
        assertEquals(0,m.puntosVisitante);
    }
    @Test
    public void test3(){
        MarcadorBaloncesto m=new MarcadorBaloncesto("Granada","Estudiantes",LocalDate.of(2000,2,28));
        assertEquals(LocalDate.of(2000,2,28),m.fecha);
        assertEquals(0,m.puntosLocal);
        assertEquals(0,m.puntosVisitante);
    }

}