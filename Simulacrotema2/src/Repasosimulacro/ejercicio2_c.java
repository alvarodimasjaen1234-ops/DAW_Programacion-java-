package Repasosimulacro;

import bpc.daw.consola.*;

import java.awt.*;

public class ejercicio2_c {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();

        //Creo la capa texto y la capa fondo
        CapaTexto capaTexto= consola.getCapaTexto();
        CapaFondo capaFondo= consola.getCapaFondo();
        //el texto de color blanco
        capaTexto.setColorTexto(Color.WHITE);


        //le pido al usuario que introduzca la cantidad
        capaTexto.println("Escribe un número (entre 0 y 255) para R:");
        int r = teclado.leerNumeroEntero();
        capaTexto.println("Escribe un número (entre 0 y 255) para G:");
        int g = teclado.leerNumeroEntero();
        capaTexto.println("Escribe un número (e2tre 0 y 255) para B:");
        int b =teclado.leerNumeroEntero();

        //Creo el color y color sólido
        Color color=new Color(r,g,b);
        FondoColorSolido fondoColorSolido=new FondoColorSolido(color);
        capaFondo.setFondo(fondoColorSolido);


        capaTexto.println("Pulsa una tecla para salir");
        teclado.leerCaracter();


    }
}
