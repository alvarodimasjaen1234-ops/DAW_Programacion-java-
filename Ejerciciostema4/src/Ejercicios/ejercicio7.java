package Ejercicios;

import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.Reproductor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        List<ArchivoMP3> lista=new ArrayList<>();
        lista.add(new ArchivoMP3("cancion.mp3"));
        lista.add(new ArchivoMP3("letitbe.mp3"));
        lista.add(new ArchivoMP3("limbo.mp3"));
        lista.add(new ArchivoMP3("waka.mp3"));
        String opcion="";
        Reproductor reproductor=null;
        while (!opcion.equals("4")) {
            System.out.println("Selecciona una canción");
            for (int i =0; i <lista.size() ; i++) {
                System.out.println("\t"+i+". " + lista.get(i).getTitulo());
            }
            System.out.println("\t4. Salir");

            opcion=new Scanner(System.in).nextLine();
            if (reproductor != null) {
                reproductor.stop();
            }
            if (opcion.matches("\\d+")) {
                int pos=Integer.parseInt(opcion);
                if (pos >= 0 && pos < lista.size()) {
                    ArchivoMP3 archivo=lista.get(pos);
                    reproductor=new Reproductor(archivo,false,false);
                    reproductor.play();
                } else if (pos==4) {
                    System.out.println("Has elegido salir");
                }else {
                    System.out.println("Opción incorrecta");
                }
            }
        }
    }
}
