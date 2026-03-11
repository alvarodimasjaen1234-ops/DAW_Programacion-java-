package simulacro;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import static java.awt.Font.*;

public class Ejercicio6 {
    public static void main(String[] args) {
        //1 Creamos la consola
        Consola c1 =new Consola();
        //2 Creamos el teclado
        Teclado t= c1.getTeclado();
        //3 Crear una capa de texto
        CapaTexto texto= c1.getCapaTexto();
        //4 Ocultar cursor
        t.setTipoCursor(Teclado.CURSOR_NULO);

        //5 Creamos el texto apartir del archivo
        File archivo=new File("COMICATE.TTF");
        try {
            Font fuente = Font.createFont(Font.TRUETYPE_FONT,archivo);
            texto.setFont(fuente);

            //6  Nos devuelve los mensajes
            texto.println("Buenos días");
            //10 Terminar el programa
            texto.println("Pulsa una tecla para salir");
            t.leerCaracter();
        } catch (FontFormatException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());        }








    }
}
