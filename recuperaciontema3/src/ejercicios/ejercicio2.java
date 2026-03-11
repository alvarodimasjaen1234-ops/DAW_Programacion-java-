package ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
       Consola consola=new Consola();
       Toolkit toolkit=Toolkit.getDefaultToolkit();
       CapaCanvas capaCanvas=consola.getCapaCanvas();
       Graphics graphics= capaCanvas.getGraphics();
       CapaTexto capaTexto= consola.getCapaTexto();Teclado teclado= consola.getTeclado();
       int anchura=100;
        int altura=100;
       Dimension dimension=new Dimension(anchura,altura);
        boolean repetir=true;
       while (repetir) {
           capaTexto.println("¿Cuántos círculos desea introducir?");
           int num=teclado.leerNumeroEntero();
           if (num <= 0) {
               System.out.println("Número no válido");
           }else {
               graphics.fillOval(100,100,anchura,altura);
               repetir=false;
            }
       }
   }
}
