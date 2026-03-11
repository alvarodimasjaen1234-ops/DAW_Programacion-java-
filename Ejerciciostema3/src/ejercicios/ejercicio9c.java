package ejercicios;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio9c {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaTexto capaTexto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        String respuesta="S";

        try {
            while (respuesta.equals("S")){
                capaTexto.println("Introduce la ruta de la imagen");
                String ruta= teclado.leerCadenaCaracteres();
                File archivo=new File(ruta);
                CapaFondo capaFondo= consola.getCapaFondo();
                BufferedImage bufferedImage= ImageIO.read(archivo);
                FondoImagen fondoImagen=new FondoImagen(bufferedImage);
                fondoImagen.setEscalado(true);
                capaTexto.cls();
                capaFondo.setFondo(fondoImagen);
                Thread.sleep(2000);
                capaTexto.println("¿Desea poner otra imagen?");
                respuesta= teclado.leerCadenaCaracteres();
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
