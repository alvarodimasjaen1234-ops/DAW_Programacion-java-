package Repasosimulacro;

import bpc.daw.consola.*;

import java.awt.*;

public class ejercicio2_d {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();
        //Creo el teclado
        Teclado teclado= consola.getTeclado();

        //Creo la capa fondo
        CapaFondo capaFondo= consola.getCapaFondo();

        //Creo la capa texto y el color del texto
        CapaTexto capaTexto= consola.getCapaTexto();
        capaTexto.setColorTexto(Color.WHITE);

        //le pido al usuario que introduzca la cantidad
        capaTexto.println("Introduce una cantidad entre (0 y 255) para R");
        int R=teclado.leerNumeroEntero();
        capaTexto.println("Introduce una cantidad entre (0 y 255) para G");
        int G=teclado.leerNumeroEntero();
        capaTexto.println("Introduce una cantidad entre (0 y 255) para B");
        int B=teclado.leerNumeroEntero();

        //Creo el color y el fondo color sólido
        Color color=new Color(R,G,B);
        FondoColorSolido fondoColorSolido=new FondoColorSolido(color);
        capaFondo.setFondo(fondoColorSolido);

        //le digo al usuario que salga del programa
        capaTexto.println("Pulsa una tecla para salir");
        teclado.leerCaracter();



    }
}
