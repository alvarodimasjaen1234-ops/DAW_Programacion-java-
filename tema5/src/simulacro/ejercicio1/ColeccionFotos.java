package simulacro.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public interface ColeccionFotos  {
    public  int  getNumeroFotos();
    public  boolean  existeFoto(String nombre);
    public  Foto  getFoto(String nombre);
    public  boolean  borrarFoto(String nombre);
    public  List<Foto>getFotos(Tamaño tamaño);
    default List<Foto>getFotos(String[] nombres){
        List<Foto> fotos=new ArrayList<>();
        for (String nombre: nombres){
            if (this.existeFoto(nombre)) {
                fotos.add(this.getFoto(nombre));
            }
        }
        return fotos;
    }

    default boolean estaVacia(){
        return this.getNumeroFotos()==0;
    }

}
