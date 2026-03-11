package simulacro.ejercicio1;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public record Foto(String nombre, int ancho, int alto, Tamaño tamaño, Image imagen) {
    public Foto{
        if (ancho<=0 || alto<=0){
            throw new IllegalArgumentException("medidas incorrectas");
        }
        if (imagen == null) {
            throw new IllegalArgumentException("la imagen es null");
        }
    }
    public Foto(String nombre, Image imagen){
        this(nombre,imagen.getHeight(null),imagen.getWidth(null),Tamaño.getTamaño(imagen.getWidth(null), imagen.getHeight(null)),imagen);
    }

    public boolean mayorQue(Foto f){
        return this.tamaño.ordinal()> f.tamaño.ordinal();
    }

    public Foto toBlancoNegro(){
        BufferedImage bufferedImage=new BufferedImage(imagen.getWidth(null),imagen.getHeight(null),BufferedImage.TYPE_BYTE_GRAY);
        Graphics graphics= bufferedImage.getGraphics();
        graphics.drawImage(this.imagen,0,0,this.imagen.getWidth(null),this.imagen.getHeight(null),null);

        return new Foto(this.nombre,bufferedImage);
    }

    public static Foto cargarFoto(String ruta)throws IOException{
        Foto foto=null;
        Image img=ImageIO.read(new File(ruta));
        int indicePunto=ruta.lastIndexOf('.');
        foto=new Foto(ruta.substring(0,indicePunto),img);
        return foto;
    }
}
