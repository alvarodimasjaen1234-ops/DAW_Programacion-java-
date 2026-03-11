package ejercicios;

import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.text.Format;
import java.util.Scanner;

public class ejercicio31 {
    public static void main(String[] args) {
        //creo la consola, capa texto y el teclado
        Consola consola=new Consola();
        CapaTexto texto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();
        //imprimo por pantalla y le digo al usuario que introduzca un número
        texto.printct(13," Introduce una cantidad de segundos ");
        int segundos= teclado.leerNumeroEntero();
        for (int i = segundos; i >= 0; i--) {
            texto.cls();
            texto.setTamTexto(30);
            texto.printct(10, "" + i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
