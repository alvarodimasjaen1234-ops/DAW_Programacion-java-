package examen;

import javax.swing.plaf.PanelUI;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

public interface Camara {
    public static final int ANCHO_CAMARA=400;
    public static final int ALTO_CAMARA=256;

    public abstract void encender();
    public abstract void apagar();
    public abstract void reparar();
    public abstract Estado getEstado();
    public abstract String getObjetivo();
    public abstract BufferedImage getImagenEncendida(LocalDateTime momento);
    public default BufferedImage getImagenApagada(){
        BufferedImage bufferedImage=new BufferedImage(ANCHO_CAMARA,ALTO_CAMARA,BufferedImage.TYPE_INT_ARGB);
        Graphics graphics= bufferedImage.getGraphics();
        graphics.setColor(Color.BLACK);
        graphics.drawRect(0,0,ANCHO_CAMARA,ALTO_CAMARA);
        return bufferedImage;
    }
    public default BufferedImage getImagenAveriada(){
        BufferedImage bufferedImage=new BufferedImage(ANCHO_CAMARA,ALTO_CAMARA,BufferedImage.TYPE_INT_ARGB);
        Graphics graphics= bufferedImage.getGraphics();
        graphics.setColor(Color.GRAY);
        Random random=new Random();
        graphics.drawRect(random.nextInt(), random.nextInt(), 400,30);
        return bufferedImage;
    }
//    public default BufferedImage getImagen(LocalDateTime momento){
//
//    }
//    public default boolean estaEncendida(){
//        if (!this.estaEncendida()) {
//
//        }
//    }
//    public static BufferedImage getImagenNegra(int ancho,int alto){
//        BufferedImage bufferedImage=new BufferedImage(ancho,alto,BufferedImage.TYPE_INT_ARGB);
//
//    }
}
