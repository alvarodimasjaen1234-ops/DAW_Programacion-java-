package tema5.ejercicio6;

import java.awt.*;

public class Punto {
    public int x;
    public int y;
    public Punto(){
        this(0,0);
        /*
        this.x = 0;
        this.y = 0;
         */
    }
    public Punto(int x, int y){
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension dimension = toolkit.getScreenSize();
        if(x>dimension.width || y>dimension.height || x<0 || y<0){
            this.x = dimension.width;
            this.y = dimension.height;
        }else{
            this.x = x;
            this.y = y;
        }
    }
    public Punto(Punto p){
        this(p.x/2,p.y/2);
        /*
        this.x = p.x/2;
        this.y = p.y/2;
         */
    }
    public Punto(double angulo, double distancia){
        this(
                (int)(distancia*Math.cos(Math.toRadians(angulo))),
                (int)(distancia*Math.sin(Math.toRadians(angulo)))
                );

    }
}
