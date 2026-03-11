import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.Random;

public class ejercicio3 {
    public static void main(String[] args) {

        Consola consola = new Consola();
        CapaCanvas canvas = consola.getCapaCanvas();
        Graphics g = canvas.getGraphics();


        Random r = new Random();

        int altura = 100;
        int y = 50;
        int x = 10;

        int ancho = r.nextInt(799) + 10;

        for (int i = 0; i < 10; i++) {
            if (i != 0) {
                ancho = r.nextInt(ancho - 9) + 10;
            }

            int rojo = r.nextInt(256);
            int verde = r.nextInt(256);
            int azul = r.nextInt(256);

            g.setColor(new Color(rojo, verde, azul));
            g.fillRect(x, y, ancho, altura);

            x = x + ancho;
        }
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
