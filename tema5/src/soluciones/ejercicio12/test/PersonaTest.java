package soluciones.ejercicio12.test;

import org.junit.Test;
import soluciones.ejercicio10.DNI;
import soluciones.ejercicio10.Persona;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;

public class PersonaTest {
    @Test
    public void test1(){
        Persona persona = new Persona("Pepe",new DNI("12345678B"),1500, LocalDate.of(2007,3,8));
        assertEquals("Pepe",persona.nombre);
        assertEquals(1500,persona.sueldo,0.01);
        assertEquals(12345678,persona.dni.numero);
        assertEquals('B',persona.dni.letra);
        assertEquals(LocalDate.of(2007,3,8),persona.fechaNacimiento);
    }
    @Test
    public void test2(){
        Persona persona = new Persona("Pepe",new DNI(12345678,'B'),1500, LocalDate.of(2007,3,8));
        assertEquals("Pepe",persona.nombre);
        assertEquals(12345678,persona.dni.numero);
        assertEquals('B',persona.dni.letra);
        assertEquals(1500,persona.sueldo,0.01);
        assertEquals(LocalDate.of(2007,3,8),persona.fechaNacimiento);
    }
    @Test
    public void test3(){
        Persona persona = new Persona("Antonio",new DNI("88776655X"));
        assertEquals("Antonio",persona.nombre);
        assertEquals(88776655,persona.dni.numero);
        assertEquals('X',persona.dni.letra);
        assertEquals(900,persona.sueldo,0.01);
        assertEquals(LocalDate.now().minusYears(20),persona.fechaNacimiento);
    }
    @Test
    public void test4(){
        Persona persona = new Persona("Antonio",new DNI(88776655,'X'));
        assertEquals("Antonio",persona.nombre);
        assertEquals(88776655,persona.dni.numero);
        assertEquals('X',persona.dni.letra);
        assertEquals(900,persona.sueldo,0.01);
        assertEquals(LocalDate.now().minusYears(20),persona.fechaNacimiento);
    }

    @Test
    public void test5(){
        Persona persona=new Persona("Juan",11111111,'H',1500,LocalDate.now());
        assertEquals(0,persona.cuenta.saldo);

        for (int i = 0; i < 3; i++) {
            persona.cobrarSueldo();
        }
        assertEquals(4500,persona.cuenta.saldo);

        persona.aumentarSueldo(25);

        assertEquals(6375,persona.cuenta.saldo);
    }
}