package ejercicios;

import bpc.daw.consola.Consola;

import java.awt.*;

public class ejercicio24 {
    public static void main(String[] args) {
        //Creo la consola
        Consola consola=new Consola();

        //obtener las medidas
        Dimension dimension=new Dimension();
        int ancho=(int) dimension.getWidth();
        int alto = (int) dimension.getHeight();

        //guardar en x y las coordenadas centro pantalla
        Point point=new Point();
        double x=point.getX();
        double y= point.getY();

        //elijo dos boolean
        boolean bol1=true;
        boolean bol2=true;
        for (int i = 0; i < 500000000; i++) {
            if (bol1==true){
            //la x se mueve hacia arriba


            }else {
            //x hacia abajo

            }
            if (bol2==true){
                //y se mueve hacia arriba
            }else {
                //y hacia abajo
            }
           // boolean debajoPan
           // if (debajoPan==true){
                //y = a 0
           // }else {
                //poner alto de la pantalla

            }
            //boolean derechaPan
            //if (derechaPan == true) {
                //x = a 0
            //}else {
               //ancho de la pantalla
            }
            //uso capa canvas y graphics para dibujar


        }
    //}
//}
