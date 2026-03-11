package Ejercicios;

import bpc.daw.mario.Mario;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ejercicio5c {
    public static void main(String[] args) {
        Toolkit toolkit=Toolkit.getDefaultToolkit();
        Dimension dimension=toolkit.getScreenSize();
        int ancho= dimension.width;
        int alto= dimension.height;
        int posX=ancho/10;
        int posY=alto/2;
        List<Mario> marios=new ArrayList<>();
        for (int i =0; i <10 ; i++) {
            marios.add(new Mario(i*posX,posY));
        }
        for (int i =0; i < marios.size() ; i++) {
            if (i % 2 == 0) {
                marios.get(i).andarHacia(0,0);
            }else {
                marios.get(i).andarHacia(1024,0);
            }
        }
    }
}
