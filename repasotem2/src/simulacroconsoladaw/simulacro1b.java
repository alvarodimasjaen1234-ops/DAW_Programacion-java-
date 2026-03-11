package simulacroconsoladaw;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;

public class simulacro1b {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaTexto capaTexto= consola.getCapaTexto();

        capaTexto.setColorTexto(Color.RED);
        capaTexto.situarCursor(13,23);
        capaTexto.println("bienvenidos al instituto");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
