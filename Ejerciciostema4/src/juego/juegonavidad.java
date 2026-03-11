package juego;

import bpc.daw.consola.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.security.Key;

public class juegonavidad {
    public static void main(String[] args) {
        Consola consola=new Consola();
        CapaSprites capaSprites= consola.getCapaSprites();
        CapaCanvas capaCanvas=consola.getCapaCanvas();
        Graphics graphics= capaCanvas.getGraphics();
        Teclado teclado= consola.getTeclado();
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();
        int ancho = dimension.width;
        int alto= dimension.height;

        //rectángulo con la cámara
        Rectangle camara=new Rectangle(0,0,ancho,alto);

        //cargamos la imagenes
        try {
            BufferedImage bfjugador= ImageIO.read(new File("animacion.png"));
            BufferedImage bfskull =ImageIO.read(new File("skull.png"));
            BufferedImage bffondo=ImageIO.read(new File("fondo1.jpg"));

            //tabla de reactángulos del sprite del jugador
            Rectangle[][] reactanguloJugador={
                    {
                        new Rectangle(30,11,75,114),
                        new Rectangle(125,16,89,118),
                        new Rectangle(217,12,108,103),
                    },
                    {
                        new Rectangle(0,154,94,106),
                        new Rectangle(111,150,103,107),
                        new Rectangle(225,149,87,120)
                    },
            };
            //fila en la tabla de rectánguls del jugador
            int direccion=0;
            //columna en la tabl del jugador
            int animacion=0;

            //creo el sprite del jugador
            Sprite jugador= capaSprites.crearSprite(bfjugador,reactanguloJugador[direccion][animacion],50,600);
            int contadorAnimacion=0;
            //game loop
            boolean repetir=true;
            while (repetir) {

                //movemos el jugador a la derecha
                if (teclado.teclaPulsada(KeyEvent.VK_RIGHT)){
                    if (jugador.getX() < ancho / 2 || camara.x + ancho >= bffondo.getWidth()) {
                        if (jugador.getX() + jugador.getAnchura() < ancho) {
                            jugador.moverX(5);
                        }else {
                            repetir=false;
                        }
                    }else {
                        camara.x+=5;
                    }
                    direccion=0;
                    contadorAnimacion++;
                    if (contadorAnimacion == 10) {
                        contadorAnimacion=0;
                        animacion++;
                        if (animacion == reactanguloJugador[direccion].length ){
                            animacion=0;
                        }
                        jugador.setRectanguloFrame(reactanguloJugador[direccion][animacion]);
                    }

                }

                //movemos el jugador a la izquierda
                if (teclado.teclaPulsada(KeyEvent.VK_LEFT)){
                    if (jugador.getX()>ancho / 2 || camara.x<=0){
                        if (jugador.getX()>=0 ) {
                            jugador.moverX(-5);
                        }
                    }else {
                        camara.x-=5;
                    }
                    direccion=1;
                    contadorAnimacion++;
                    if (contadorAnimacion == 10) {
                        contadorAnimacion=0;
                        animacion++;
                        if (animacion == reactanguloJugador[direccion].length ){
                            animacion=0;
                        }
                        jugador.setRectanguloFrame(reactanguloJugador[direccion][animacion]);
                    }

                }

                //dibujamos el fondo
                graphics.drawImage(
                        bffondo,
                        0,0,ancho,alto,
                        camara.x,camara.y,camara.x+ancho,camara.y+alto,
                        null
                );


                //escape para salir del juego
                if (teclado.teclaPulsada(KeyEvent.VK_ESCAPE)){
                    repetir=false;
                }

                //limitamos el bucle a 60 frames por segundo
                consola.esperarSiguienteFrame();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
