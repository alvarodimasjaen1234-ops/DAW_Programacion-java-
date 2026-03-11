package simulacroconsoladaw;

import bpc.daw.consola.*;

import java.awt.*;
import java.util.Scanner;

public class simulacro2 {
    public static void main(String[] args) {
        //1 creo la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        //Creo la capa de fondo
        CapaFondo capaFondo= consola.getCapaFondo();

        //Creamos la capa de texto
        CapaTexto capaTexto= consola.getCapaTexto();
        capaTexto.setColorTexto(Color.WHITE);

        //Le pido la R al usuario
        capaTexto.println("Dime un número entre (0 y 255) para la letra R");
        int R=teclado.leerNumeroEntero();
        //Le pido la G al usuario
        capaTexto.println("Dime un número entre (0 y 255) para la letra G");
        int G=teclado.leerNumeroEntero();
        //Le pido la B al usuario
        capaTexto.println("Dime un número entre (0 y 255) para la letra B");
        int B =teclado.leerNumeroEntero();

        //Creamos el color
        Color color=new Color(R,G,B);
        FondoColorSolido fondoColorSolido= new FondoColorSolido(color);
        capaFondo.setFondo(fondoColorSolido);

        //Finalizamos el programa
        capaTexto.println("Pulsa una tecla para salir");

        teclado.leerCaracter();
    }
}
