package Repasosimulacro;

import bpc.daw.consola.*;

import java.awt.*;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
       //1 creo la consola
        Consola consola=new Consola();

        //Creo el teclado
        Teclado teclado= consola.getTeclado();

        //3 Creo la capa fondo
        CapaFondo capaFondo= consola.getCapaFondo();

        //4  Creamos la capa texto para que nos devuelva los mensajes
        CapaTexto capaTexto= consola.getCapaTexto();
        capaTexto.setColorTexto(Color.WHITE);

        //5 Le pido la letra R al usuario
        capaTexto.println("Dime un número del (0 al 255) para la letra R");
        int R= teclado.leerCaracter();
        //6 Le pido la letra G al usuario
        capaTexto.println("Dime un número del (0 al 255) para la letra G");
        int G= teclado.leerCaracter();
        //7 Le pido la letra B al usuario
        capaTexto.println("Dime un número del (0 al 255) para la letra B");
        int B= teclado.leerCaracter();

        //Creamos el color
        Color colorFondo=new Color(R,G,B);
        FondoColorSolido fondoColorSolido=new FondoColorSolido(colorFondo);
        capaFondo.setFondo(fondoColorSolido);

        //Finalizamos el programa
        capaTexto.println("Pulsa una tecla para salir");
        teclado.leerCaracter();

    }
}
