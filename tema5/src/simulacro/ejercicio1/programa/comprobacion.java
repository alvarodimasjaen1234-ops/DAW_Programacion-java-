package simulacro.ejercicio1.programa;

import simulacro.ejercicio1.Foto;

import javax.imageio.ImageIO;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;

public class comprobacion {
    public static void main(String[] args) {
        try {
            Foto foto = Foto.cargarFoto("foto1.jpg");
            foto = foto.toBlancoNegro();
            ImageIO.write((RenderedImage) foto.imagen(),"png",new File("blanco_negro.png"));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
