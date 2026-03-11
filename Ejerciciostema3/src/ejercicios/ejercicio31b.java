package ejercicios;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;

public class ejercicio31b {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaTexto capaTexto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();

        capaTexto.printct(15, " Introduce un número ");
        int numero= teclado.leerNumeroEntero();
        for (int i = numero; i >=0 ; i--) {
            capaTexto.cls();
            capaTexto.setTamTexto(30);
            capaTexto.printct(10, "" +  i);
            try {
             Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

        }
    }
}
