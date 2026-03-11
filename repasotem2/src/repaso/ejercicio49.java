package repaso;

import daw.efectoimagen.EfectoBuilder;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio49 {
    public static void main(String[] args) {
        String ruta;
        System.out.println("Introduce la ruta de una imagen");
        ruta=new Scanner(System.in).nextLine();
        try {
            File file=new File(ruta);
            BufferedImage bf=ImageIO.read(file);
            EfectoBuilder efectoBuilder=new EfectoBuilder(bf);
            //aplico efecto invertir
            efectoBuilder.aplicarEfecto(EfectoBuilder.INVERTIR);
            //blurred
            efectoBuilder.aplicarEfecto(EfectoBuilder.BLURRED);
            //aplico efecto de escala de grises
            efectoBuilder.aplicarEfecto(EfectoBuilder.ESCALA_GRISES);
            //muestro la imagen
            efectoBuilder.build();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
