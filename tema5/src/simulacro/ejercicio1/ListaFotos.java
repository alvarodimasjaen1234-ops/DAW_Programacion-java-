package simulacro.ejercicio1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ListaFotos implements ColeccionFotos {
    private List<Foto> fotos;
    public ListaFotos(ArrayList<Foto>fotos){
        this.fotos=fotos;
    }
    public ListaFotos(){
        this(new ArrayList<>());
    }
    public boolean añadir(String rutaArchivo){
        boolean add=false;
        try {
            this.fotos.add(Foto.cargarFoto(rutaArchivo));
            add=true;
        } catch (IOException e) {
            System.out.println("Error al añadir la foto: " + e.getMessage());
        }
        return add;
    }

    @Override
    public int getNumeroFotos() {
        return this.fotos.size();
    }

    @Override
    public boolean existeFoto(String nombre) {
        boolean encontrado=false;
        for (int i = 0; i < this.fotos.size() && !encontrado; i++) {
            if (this.fotos.get(i).nombre().equals(nombre)){
                encontrado=true;
            }
        }
        return encontrado;
    }

    @Override
    public Foto getFoto(String nombre) {
        Foto foto = null;
        for(int i=0; i<this.fotos.size() && foto==null; i++){
            if(this.fotos.get(i).nombre().equals(nombre)){
                foto = this.fotos.get(i);
            }
        }
        if(foto==null){
            throw new NoSuchElementException("Foto no encontrada");
        }
        return foto;
    }

    @Override
    public boolean borrarFoto(String nombre) {
        boolean borrado = false;

        for(int i=0; i<this.fotos.size() && !borrado ;i++){
            if(this.fotos.get(i).nombre().equals(nombre)){
                this.fotos.remove(i);
                borrado = true;
            }
        }
        return borrado;
    }

    @Override
    public List<Foto> getFotos(Tamaño tamaño) {
        List<Foto> lista = new ArrayList<>();
        for(Foto f: this.fotos){
            if(f.tamaño().equals(tamaño)){
                lista.add(f);
            }
        }
        return lista;
    }
}
