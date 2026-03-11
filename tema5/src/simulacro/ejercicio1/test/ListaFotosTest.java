package simulacro.ejercicio1.test;

import org.junit.Test;
import simulacro.ejercicio1.Foto;
import simulacro.ejercicio1.ListaFotos;

import java.util.List;

import static org.junit.Assert.*;

public class ListaFotosTest {
    @Test
    public void test1(){
        ListaFotos lista = new ListaFotos();
        assertTrue(lista.estaVacia());
        assertFalse(lista.borrarFoto("prueba"));
        lista.añadir("alhambra.jpg");
        assertTrue(lista.existeFoto("alhambra"));
    }
//    @Test
//    public void test2(){
//        ListaFotos lista = new ListaFotos();
//        lista.añadir("foto1.jpg");
//        lista.añadir("foto2.jpg");
//        lista.añadir("alhambra.jpg");
//        lista.añadir("hlanz.jpg");
//        assertEquals(4,lista.getNumeroFotos());
//        Foto foto = lista.getFoto("alhambra");
//        assertEquals(612,foto.ancho());
//        assertEquals(408,foto.alto());
//        lista.borrarFoto("foto2");
//        assertEquals(3,lista.getNumeroFotos());
//    }
    @Test
    public void test3(){
        ListaFotos lista = new ListaFotos();
        lista.añadir("foto1.jpg");
        lista.añadir("foto2.jpg");
        lista.añadir("alhambra.jpg");
        lista.añadir("hlanz.jpg");
        String[] fotos = {"foto1","alhambra","hlanz"};

        List<Foto> listaFotos = lista.getFotos(fotos);
        assertEquals(3,listaFotos.size());

        for(int i=0; i<fotos.length; i++){
            assertEquals(fotos[i],listaFotos.get(i).nombre());
        }
    }
    @Test(expected=java.util.NoSuchElementException.class)
    public void test4(){
        ListaFotos lista = new ListaFotos();
        lista.getFoto("granada");
        fail("No se ha lanzado la excepción");
    }


}