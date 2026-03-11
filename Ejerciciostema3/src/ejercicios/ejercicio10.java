package ejercicios;

import bpc.daw.consola.CapaCanvas;
import bpc.daw.consola.CapaTexto;
import bpc.daw.consola.Consola;
import bpc.daw.consola.Teclado;

import java.awt.*;
import java.util.Random;

public class ejercicio10 {
    public static void main(String[] args) {
        Consola consola = new Consola();
        CapaTexto capaTexto = consola.getCapaTexto();
        capaTexto.println("Introduce el número de círculos");
        Teclado teclado = consola.getTeclado();
        try{
            String circulos = teclado.leerCadenaCaracteres();
            int numCirculos = Integer.parseInt(circulos);
            if(numCirculos>0){
                capaTexto.cls();
                CapaCanvas capaCanvas = consola.getCapaCanvas();
                Graphics graphics = capaCanvas.getGraphics();
                Toolkit toolkit = Toolkit.getDefaultToolkit();
                Dimension dimension = toolkit.getScreenSize();
                Random random = new Random();
                int i=1;
                while(i<=numCirculos){
                    graphics.setColor(new Color(random.nextInt(0,256),
                            random.nextInt(0,256),random.nextInt(0,256)));
                    graphics.drawOval(random.nextInt(0,dimension.width+1),
                            random.nextInt(0,dimension.height+1),40,40);
                    i++;
                }
            }else{
                capaTexto.print("Número incorrecto");
            }
            Thread.sleep(4000);
        }catch(NumberFormatException e ){
            capaTexto.print("Número incorrecto");
            teclado.leerCaracter();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }





    }
}
