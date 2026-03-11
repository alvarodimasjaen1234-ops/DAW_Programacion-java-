package repaso;

import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.Reproductor;

public class ejercicio32 {
    public static void main(String[] args) {
        ArchivoMP3 archivoMP3=new ArchivoMP3("C:\\Users\\Álvaro\\Documents\\town-10169.mp3");
        Reproductor reproductor=new Reproductor(archivoMP3,false,false);
        reproductor.play();
        System.out.println("El título es: " + archivoMP3.getTitulo());
        System.out.println("Su autor es: " + archivoMP3.getAutor());
        System.out.println("Su duración es: " + archivoMP3.getDuracion());
    }
}
