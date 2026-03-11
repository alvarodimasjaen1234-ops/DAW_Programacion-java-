package ejercicios;

import bpc.daw.consola.*;

import java.awt.*;
import java.time.LocalTime;

public class ejercicio23 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        CapaTexto capaTexto= consola.getCapaTexto();
        CapaFondo capaFondo= consola.getCapaFondo();

        //Creo el fondolo color sólido
        FondoColorSolido fondoColorSolido=new FondoColorSolido(Color.BLACK);
        capaFondo.setFondo(fondoColorSolido);

        boolean repetir=true;
        while (repetir){
            //mostrar horas, minutos, segundos
            LocalTime localTime=LocalTime.now();
            int hora=localTime.getHour();
            int min=localTime.getMinute();
            int seg=localTime.getSecond();
            capaTexto.printct(12,hora + ":" +  min + ":" + seg);
            capaTexto.cls();

            }
            try {
             Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
    }
}
