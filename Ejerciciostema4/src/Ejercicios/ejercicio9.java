package Ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ejercicio9 {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics gf= capaCanvas.getGraphics();
        List<Rectangle> rectangles=new ArrayList<>();
        List<Color> colors=new ArrayList<>();
        int ancho=30;
        int alto=100;
        int d=ancho+10;
        Random r=new Random();
        for (int i =0; i <6 ; i++) {
            rectangles.add(new Rectangle(d*i,10,ancho,alto));
            colors.add(new Color(r.nextInt(0,256),r.nextInt(0,256),r.nextInt(0,256)));
        }
        for (int i =0; i <rectangles.size() ; i++) {
            gf.setColor(colors.get(i));
            gf.fillRect(rectangles.get(i).x,rectangles.get(i).y,rectangles.get(i).width,rectangles.get(i).height);
        }
        consola.getTeclado().setTipoCursor(Teclado.CURSOR_NULO);
        consola.getTeclado().leerCaracter();

        capaCanvas.cls();

        for (int i =0; i < rectangles.size() ; i++) {
            if (i % 2 == 0) {
                gf.setColor(colors.get(i+1));
            }else {
                gf.setColor(colors.get(i-1));
            }
            gf.fillRect(rectangles.get(i).x,rectangles.get(i).y,rectangles.get(i).width,rectangles.get(i).height);
        }
        consola.getTeclado().leerCaracter();
    }
}
