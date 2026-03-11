package simulacro;

import bpc.daw.consola.*;

import java.awt.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        //creamos la consola
        Consola c1=new Consola();

        //creamos el teclado
        Teclado t= c1.getTeclado();

        //creamos la capa de fondo
        CapaFondo fondo= c1.getCapaFondo();

        //creamos la capa texto para que nos devuelvan los mensajes
        CapaTexto texto= c1.getCapaTexto();
        texto.setColorTexto(Color.WHITE);

        //pedimos los tres valores
        texto.println("Dime un número entre (0-255) para la letra R:");
        int r= t.leerNumeroEntero();
        texto.println("Dime un número entre (0-255) la letra G:");
        int g= t.leerNumeroEntero();
        texto.println("Dime un número entre (0-255) la letra B:");
        int b= t.leerNumeroEntero();

        //creamos el color
        Color colorFondo=new Color(r,b,g);
        FondoColorSolido fondoColor=new FondoColorSolido(colorFondo);
        fondo.setFondo(fondoColor);

        //Mostrar mensaje final
        texto.println("Pulsa una tecla para salir");
        t.leerCaracter();





    }
}
