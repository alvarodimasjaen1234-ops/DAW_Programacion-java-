import daw.efectoimagen.EfectoBuilder;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;


public class Ejercicio49 {
    public static void main(String[] args) {
        System.out.println("Dime una ruta de un archivo");
        String ruta="tiger.jpg";
        File archivo = new File(ruta);
        try {
            BufferedImage im1= ImageIO.read(archivo);
            EfectoBuilder efectoBuilder=new EfectoBuilder(im1);
            efectoBuilder.aplicarEfecto(EfectoBuilder.INVERTIR);
            efectoBuilder.aplicarEfecto(EfectoBuilder.BLURRED);
            efectoBuilder.aplicarEfecto(EfectoBuilder.ESCALA_GRISES);
            //muestro la imagen
            efectoBuilder.build();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }











    }
}
