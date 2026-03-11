package Repasosimulacro;

import bpc.daw.consola.*;

import java.awt.*;

public class ejercicio2_e {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();

        //Creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();

        //Le pregunto al usuario
        capaTexto.println("Introduce un número entre (0 y 255) para la letra R");
        int r=teclado.leerNumeroEntero();
        capaTexto.println("Introduce un número entre (0 y 255) para la letra G");
        int g=teclado.leerNumeroEntero();
        capaTexto.println("Introduce un número entre (0 y 255) para la letra B");
        int b=teclado.leerNumeroEntero();

        //Creo el color
        Color color=new Color(r,g,b);

        //Creo la capa fondo
        CapaFondo capaFondo= consola.getCapaFondo();
        FondoColorSolido colorSolido=new FondoColorSolido(color);
        capaFondo.setFondo(colorSolido);

        //Salir del programa
        capaTexto.println("Pulse una tecla para salir del programa");
        teclado.leerCaracter();


    }
}
