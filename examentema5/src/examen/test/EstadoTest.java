package examen.test;

import examen.Estado;
import org.junit.Test;

import static org.junit.Assert.*;

public class EstadoTest {
    @Test
    public void test1(){
        assertEquals(true, Estado.ENCENDIDA_OK.estaEncendido());
        assertEquals(false,Estado.APAGADA.estaEncendido());
    }

}