package ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import com.jd.reloj.Aguja;
import com.jd.reloj.Agujas;
import com.jd.reloj.Reloj;

import java.awt.*;

public class ejercicio1 {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaCanvas canvas=consola.getCapaCanvas();
        Graphics graphics= canvas.getGraphics();
        Reloj reloj=new Reloj(600,600,300,Color.red,Color.white,true,true,false);
        Aguja horas=reloj.getAguja(Agujas.HORAS);
        horas.setColor(Color.blue);
        Aguja minutos=reloj.getAguja(Agujas.MINUTOS);
        minutos.setColor(Color.red);
        reloj.dibujar(graphics);
        horas.setValor(12);
        minutos.setValor(60);
//        for (int i = 0; i < ; i++) {
//
//        }

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }


    }
}
