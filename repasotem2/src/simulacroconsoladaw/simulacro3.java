package simulacroconsoladaw;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class simulacro3 {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaFondo capaFondo= consola.getCapaFondo();
        CapaTexto capaTexto= consola.getCapaTexto();
        Teclado teclado= consola.getTeclado();
        teclado.setTipoCursor(Teclado.CURSOR_NULO);
        File file=new File("tiger.jpg");
        try {
            BufferedImage bufferedImage = ImageIO.read(file);
            FondoImagen fondoImagen=new FondoImagen(bufferedImage);
            fondoImagen.setEscalado(false);
            capaFondo.setFondo(fondoImagen);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        capaTexto.println("Pulsa una tecla para salir");
        teclado.leerCaracter();
    }
}
