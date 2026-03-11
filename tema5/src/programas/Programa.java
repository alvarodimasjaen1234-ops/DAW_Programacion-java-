package programas;

import com.animales.Perro;

import java.awt.*;

public class Programa {
    public static void main(String[] args) {
        Perro perro1=new Perro("Tom",-10, "Pastor Alemán");
        System.out.println("Nombre del perro: " + perro1.getNombre());
        System.out.println(perro1.getEdad());
        System.out.println(perro1.getRaza());
        System.out.println(perro1.getPosición());
        System.out.println(perro1.getHambriento());
        Point posicion=new Point(20,300);

        Perro perro2=new Perro("Lobo", 4, "Bichón Maltés",posicion,true);
        System.out.println(perro2.getNombre());
        System.out.println(perro2.getEdad());
        System.out.println(perro2.getRaza());
        System.out.println(perro2.getPosición());
        System.out.println(perro2.getHambriento());
        Perro perro3=new Perro("Inieta",10,"Pastor Alemán",new Point(0,0),false );
    }
}
