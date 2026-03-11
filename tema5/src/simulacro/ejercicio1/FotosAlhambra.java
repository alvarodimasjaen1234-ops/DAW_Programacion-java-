package simulacro.ejercicio1;

import java.awt.font.TextHitInfo;
import java.io.IOException;
import java.util.*;

public class FotosAlhambra implements ColeccionFotos {
    private Map<String,Foto> fotosAlhambra;
    //Como la clase FotosAlhambra es mutable (se pueden borrar fotos), hay que usar un HashMap y no un Map.of, que te
    // crearía un map inmutable.
    public FotosAlhambra(){
        this.fotosAlhambra = new HashMap<>();
        try{
            this.fotosAlhambra.put("ALHAMBRA_COLOR",Foto.cargarFoto("alhambra.jpg"));
            this.fotosAlhambra.put("ALHAMBRA_BN", Foto.cargarFoto("alhambra.jpg").toBlancoNegro());
        }catch(IOException e){
            System.out.println("Error al cargar las fotos");
        }
    }
    @Override
    public int getNumeroFotos() {
        return this.fotosAlhambra.size();
    }

    @Override
    public boolean existeFoto(String nombre) {
        boolean encontrado = false;
        for(String nom: this.fotosAlhambra.keySet()){
            if(nom.equals(nombre)){
                encontrado = true;
            }
        }
        return encontrado;
    }

    @Override
    public Foto getFoto(String nombre) {
        Foto foto = null;
        foto = this.fotosAlhambra.get(nombre);
        if(foto==null){
            throw new NoSuchElementException("foto no encontrada");
        }
        return foto;
    }

    @Override
    public boolean borrarFoto(String nombre) {
        //otra forma mejor es escribir directamente:  return this.fotosAlhambra.remove(nombre)!=null;

        /*
        boolean resultado = true;
        Foto foto = this.fotosAlhambra.remove(nombre);
        if(foto==null){
            resultado = false;
        }
        return true;
        */
        //o mejor:

        boolean resultado = true;
        Foto foto = this.fotosAlhambra.remove(nombre);
        return foto!=null;

    }

    @Override
    public List<Foto> getFotos(Tamaño tamaño) {
        List<Foto> lista = new ArrayList<>();
        for(Map.Entry<String,Foto> pareja: this.fotosAlhambra.entrySet()){
            if(pareja.getValue().tamaño().equals(tamaño)){
                lista.add(pareja.getValue());
            }
        }
        return lista;
    }
}
