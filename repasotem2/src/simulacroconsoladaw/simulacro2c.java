package simulacroconsoladaw;

import bpc.daw.consola.*;

import java.awt.*;

public class simulacro2c {
    public static void main(String[] args) {
        //creo la consola
        Consola consola=new Consola();
        //creo la capa fondo y el teclado
        CapaFondo capaFondo= consola.getCapaFondo();
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        //creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();
        capaTexto.setColorTexto(Color.WHITE);
        //pregunto al usuario la r,g,b
        capaTexto.println("Introduce un número de (0 a 255) para la letra r");
        int r=teclado.leerNumeroEntero();
        capaTexto.println("Introduce un número de (0 a 255) para la letra g");
        int g= teclado.leerNumeroEntero();
        capaTexto.println("Introduce un número de (0 a 255) para la letra b");
        int b=teclado.leerNumeroEntero();

        //creo el color
        Color color=new Color(r,g,b);
        //creo el fondo color solido
        FondoColorSolido fondoColorSolido=new FondoColorSolido(color);
        capaFondo.setFondo(fondoColorSolido);

        //finalizar el programa
        capaTexto.println("Pulsa una tecla para salir");
        teclado.leerCaracter();
    }
}
