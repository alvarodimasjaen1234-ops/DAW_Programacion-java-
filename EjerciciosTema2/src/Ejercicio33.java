import bpc.daw.reproductor.ArchivoMP3;
import bpc.daw.reproductor.PlayList;
import bpc.daw.reproductor.Reproductor;

public class Ejercicio33 {
    public static void main(String[] args) {
        ArchivoMP3 archivo=new ArchivoMP3("ruta.archivo");
        ArchivoMP3 archivo2=new ArchivoMP3("ruta.desktop");
        ArchivoMP3 archivo3=new ArchivoMP3("ruta.lugar");
        PlayList lista=new PlayList();
        lista.setTitulo("Lista de ejemplo");
        lista.getTitulo();
        //lista.añadirVarias("ruta.archivo,ruta.desktop,ruta.lugar");
        Reproductor r1=new Reproductor(archivo,true,true);
        r1.play();
    }
}
