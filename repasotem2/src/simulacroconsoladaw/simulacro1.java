package simulacroconsoladaw;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;

public class simulacro1 {
    public static void main(String[] args) {
        //creo la consola
        Consola consola=new Consola();
        //creo la capa texto
        CapaTexto capaTexto= consola.getCapaTexto();

        //le indicamos el color
        capaTexto.setColorTexto(Color.RED);

        //Imprimimos por pantalla
        capaTexto.situarCursor(13,23);
        capaTexto.println("Bienvenidos al instituto");
        //esperamos 10 segundos
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
