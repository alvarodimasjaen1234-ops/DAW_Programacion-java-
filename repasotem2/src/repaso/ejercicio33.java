package repaso;

import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.PlayList;
import bpc.daw.reproductor.Reproductor;

import java.io.IOException;

public class ejercicio33 {
    public static void main(String[] args) {
        PlayList playList=new PlayList();
        playList.setTitulo("Lista de ejemplo");
        ArchivoMP3 cancion1=new ArchivoMP3("C:\\Users\\Álvaro\\Documents\\town-10169.mp3");
        //ArchivoMP3 cancion2=new ArchivoMP3()
        //ArchivoMP3 cancion2=new ArchivoMP3()
        playList.añadir(cancion1);
       // playList.añadir(cancion2);
       // playList.añadir(cancion3);

        try {
            playList.guardar("C:\\Users\\Álvaro\\Documents\\lista.txt");
            Reproductor reproductor=new Reproductor(playList,true,false);
            reproductor.play();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
