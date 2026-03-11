package ejercicios.Persona.test;

import ejercicios.Persona.EstadoCivil;
import ejercicios.Persona.Persona;
import ejercicios.Persona.PersonaBuilder;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonaBuilderTest {
    @Test
    public void test1(){
        Persona jaime = new PersonaBuilder("Jaime", "Lara", "Ramos")
                .setTelefono("958000000")
                .setCiudad("Granada")
                .setEdad(15)
                .build();
        Persona maria = new PersonaBuilder("María","García","Pérez")
                .setCiudad("Almería")
                .setPareja(new PersonaBuilder("Juan", "Molina", "Molina")
                        .setEdad(30)
                        .setPais("Ecuador")
                        .build())
                .build();

        assertEquals("Granada", jaime.getDireccion().ciudad());
        assertEquals(15,jaime.getEdad());
        assertEquals(EstadoCivil.SOLTERO,jaime.getEstadoCivil());
        assertEquals("María",maria.getNombre());
        assertEquals("España",maria.getDireccion().pais());
        assertEquals(EstadoCivil.CASADO, maria.getEstadoCivil());
        assertEquals("Juan",maria.getPareja().getNombre());
        assertEquals(EstadoCivil.CASADO,maria.getPareja().getEstadoCivil());
        assertEquals("Ecuador",maria.getPareja().getDireccion().pais());


    }


}