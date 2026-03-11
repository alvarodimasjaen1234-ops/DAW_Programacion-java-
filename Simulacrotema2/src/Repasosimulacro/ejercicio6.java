package Repasosimulacro;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class ejercicio6 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();
        //Creo el teclado
        Teclado teclado= consola.getTeclado();
        //Creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();
        //Ocultar el cursor
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        File file=new File("COMUNNICATE.TTF");
        try {
            //creamos la fuente
            Font font=Font.createFont(Font.TRUETYPE_FONT, file);
            //cambiamos el tipo de letra
            capaTexto.setFont(font);
            //Nos devuelve el mensaje
            capaTexto.println("Buenos días");

            //terminamos el programa
            capaTexto.println("Pulsa una tecla para salir");
            teclado.leerCaracter();




        } catch (FontFormatException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
