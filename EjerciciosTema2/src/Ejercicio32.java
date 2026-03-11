import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.Reproducible;
import bpc.daw.reproductor.Reproductor;

public class Ejercicio32 {
    public static void main(String[] args) {
        ArchivoMP3 archivo=new ArchivoMP3("ruta.archivo");
        Reproductor r1=new Reproductor(archivo,false,true);
        r1.play();
        String titulo= archivo.getTitulo();
        String autor=archivo.getAutor();
        long duracion= archivo.getDuracion();
        System.out.println("El título de la canción es: " + titulo);
        System.out.println("El autor es: " + autor);
        System.out.println("La duración es: " + duracion);
    }
}
