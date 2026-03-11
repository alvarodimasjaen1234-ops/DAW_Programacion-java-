package ejercicios;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //Creo una capa de fondo y teclado
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaTexto capaTexto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();
        //cursor nulo
        teclado.setTipoCursor(Teclado.CURSOR_NULO);

        //creo la respuesta
        char respuesta='S';

        //creo el while
        while (respuesta=='S' || respuesta == 's'){
            //Dime la ruta de una imagen
            capaTexto.println("Dime la ruta de una imagen");
            String ruta= teclado.leerCadenaCaracteres();

            File file=new File(ruta);

        try {
            BufferedImage bufferedImage= ImageIO.read(file);
            //Creo el fondo imagen y lo añado al fondo
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            CapaFondo capaFondo1= consola.getCapaFondo();

            //cambiamos el fondo
            capaFondo1.setFondo(fondoImagen);

            capaTexto.println("Desea poner otra imagen? (S para sí)");
            teclado.leerCaracter();

        }catch (IOException e){
            System.out.println(e.getMessage());

            }

        }
        capaTexto.println("Programa finalizado. Pulse una tecla para salir.");
        teclado.leerCaracter();
    }
}
