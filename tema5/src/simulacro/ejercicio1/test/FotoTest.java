package simulacro.ejercicio1.test;

import org.junit.Test;
import simulacro.ejercicio1.Foto;
import simulacro.ejercicio1.Tamaño;

import java.io.IOException;

import static org.junit.Assert.*;

public class FotoTest {
    @Test
    public void test1(){
        try {
            Foto foto = Foto.cargarFoto("foto1.jpg");
            assertEquals("foto1",foto.nombre());
            assertEquals(800,foto.ancho());
            assertEquals(600,foto.alto());
            assertEquals(Tamaño.Pequeño,foto.tamaño());

        } catch (IOException e) {
            fail("Error al cargar la foto");
        }
    }
    @Test
    public void test2(){
        try {
            assertTrue(Foto.cargarFoto("foto2.jpg").mayorQue(Foto.cargarFoto("foto1.jpg")));
        } catch (IOException e) {
            fail("Error al cargar las fotos");
        }
    }
}