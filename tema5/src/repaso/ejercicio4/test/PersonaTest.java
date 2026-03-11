package repaso.ejercicio4.test;

import org.junit.Test;
import repaso.ejercicio4.DNI;
import repaso.ejercicio4.Persona;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class PersonaTest {
    @Test
    public void test1(){
        Persona p=new Persona("Pepe",new DNI(12345678,'B'),1500, LocalDate.of(2007,3,8));
        assertEquals("Pepe",p.nombre);
        assertEquals(1500,p.sueldo,0.01);
        assertEquals(12345678,p.dni.número);
        assertEquals('B',p.dni.letra);
        assertEquals(LocalDate.of(2007,3,8),p.fechaNacimiento);
    }
    @Test
    public void test2(){
        Persona persona = new Persona("Pepe",12345678,'B',1500, LocalDate.of(2007,3,8));
        assertEquals("Pepe",persona.nombre);
        assertEquals(1500,persona.sueldo,0.01);
        assertEquals(12345678,persona.dni.número);
        assertEquals('B',persona.dni.letra);
        assertEquals(LocalDate.of(2007,3,8),persona.fechaNacimiento);
    }
    @Test
    public void test3(){
        Persona p=new Persona("Antonio",new DNI("88776655X"));
        assertEquals("Antonio",p.nombre);
        assertEquals(88776655,p.dni.número);
        assertEquals('X',p.dni.letra);
        assertEquals(900,p.sueldo,0.01);
        assertEquals(LocalDate.now().minusYears(20),p.fechaNacimiento);
    }
    @Test
    public void test4(){
        Persona p=new Persona("Antonio",88776655,'X');
        assertEquals("Antonio",p.nombre);
        assertEquals(88776655,p.dni.número);
        assertEquals('X',p.dni.letra);
        assertEquals(900,p.sueldo,0.01);
        assertEquals(LocalDate.now().minusYears(20),p.fechaNacimiento);
    }

}