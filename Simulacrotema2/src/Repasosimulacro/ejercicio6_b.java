package Repasosimulacro;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class ejercicio6_b {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo le teclado y oculto el cursor
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();

        //le paso el archivo
        File letra=new File("COMICATE.TTF");

        try {
            Font font=Font.createFont(Font.TRUETYPE_FONT,letra);
            capaTexto.setFont(font);
            capaTexto.situarCursor(13,29);

            //escribimos lo mensajes
            capaTexto.println("Buenos días");




        } catch (FontFormatException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try {
            //terminar el programa
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

    }
}
