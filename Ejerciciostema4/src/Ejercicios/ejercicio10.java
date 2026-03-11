package Ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ejercicio10 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        CapaCanvas capaCanvas = consola.getCapaCanvas();
        Graphics graphics = capaCanvas.getGraphics();
        CapaTexto texto = consola.getCapaTexto();
        Teclado teclado = consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        List<Rectangle> lista=new ArrayList<>();
        Random random=new Random();
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();
        int ancho= dimension.width-50;
        int alto=dimension.height-50;

        for (int i =0; i <50 ; i++) {
            lista.add(new Rectangle(random.nextInt(ancho),random.nextInt(alto),50,50));
        }
        String opcion="";
        do {
            capaCanvas.cls();
            texto.cls();
            texto.println("Elige una opción: " +
                    "\n\t1. Dibujar los rectángulos sin ningún color." +
                    "\n\t2. Dibujar los rectángulos con color rojo." +
                    "\n\t3. Dibujar los rectángulos con color verde." +
                    "\n\t4. Salir.");
            opcion= teclado.leerCadenaCaracteres();
            texto.cls();
            switch (opcion){
                case "1"-> {
                    for(Rectangle r: lista){
                        graphics.drawRect(r.x,r.y, r.width, r.height);
                    }
                }
                case "2" ->{
                    graphics.setColor(Color.RED);
                    for (Rectangle r: lista){
                        graphics.fillRect(r.x, r.y, r.width,r.height);
                    }
                }
                case "3"-> {
                    graphics.setColor(Color.GREEN);
                    for (Rectangle r: lista){
                        graphics.fillRect(r.x,r.y,r.width,r.height);
                    }
                }
                case "4"-> {
                    texto.println("Has elegido salir");
                }
                default -> {
                    texto.println("Opción incorrecta");
                }
            }
            teclado.leerCaracter();
        }while (!opcion.equals("4"));
    }
}
