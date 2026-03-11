package ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;

import java.awt.*;
import java.util.Scanner;

public class ejercicio25 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Capa texto
        CapaTexto capaTexto= consola.getCapaTexto();
        //preguntar al usuario num segundos
        capaTexto.println("Introduce los segundos");
        int num=new Scanner(System.in).nextInt();

        for (int i = 0; i < num; i++) {
            //con capa canvas y graphics dibujo el rectángulo relleno
            CapaCanvas capaCanvas=consola.getCapaCanvas();
            Graphics graphics= capaCanvas.getGraphics();
            //graphics.drawRect();
            Rectangle rectangleBlanco=new Rectangle(20,10);
            Rectangle rectangleAzul=new Rectangle((20/num)*i,10);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
