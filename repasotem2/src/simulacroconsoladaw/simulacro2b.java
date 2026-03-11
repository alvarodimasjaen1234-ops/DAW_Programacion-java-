package simulacroconsoladaw;

import bpc.daw.consola.*;

import java.awt.*;

public class simulacro2b {
    public static void main(String[] args) {
        Consola consola=new Consola(); //creación de consola
        CapaTexto capaTexto= consola.getCapaTexto(); //creación de capa texto
        capaTexto.setColorTexto(Color.WHITE); //creo el texto blanco
        Teclado teclado= consola.getTeclado(); //creación de teclado
        teclado.setTipoCursor(Teclado.CURSOR_NULO); //cursor nulo
        CapaFondo capaFondo= consola.getCapaFondo(); //creamos la capa fondo

        capaTexto.println("Dime un número entre (0 y 255) para la letra r");
        int r= teclado.leerNumeroEntero();
        capaTexto.println("Dime un número entre (0 y 255) para la letra g");
        int g= teclado.leerNumeroEntero();
        capaTexto.println("Dime un número entre (0 y 255) para la letra b");
        int b= teclado.leerNumeroEntero();

        Color color=new Color(r,g,b); //creo el color y le paso lo que ha introducido el usuario
        FondoColorSolido fondoColorSolido=new FondoColorSolido(color); //creo el fondo color solido y le paso el color
        capaFondo.setFondo(fondoColorSolido); //cambio el fondo

        capaTexto.setColorTexto(Color.black);
        capaTexto.println("Pulsa una tecla para salir");

        teclado.leerCaracter();

    }
}
