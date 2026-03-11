package soluciones.ejercicio48;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Restaurante {
    private String nombre;
    Map<String,Integer> platos;

    public Restaurante(String n, String[] pl, int[] pr){
        this.nombre = n;
        this.platos = new HashMap<>();
        for(int i=0; i<pl.length; i++){
            this.platos.put(pl[i],pr[i]);
        }
    }
    public Restaurante(String n){
        this(n,new String[]{"bocadillo","filete","sopa","ensalada","caviar"},new int[]{5,15,8,9,30});
    }
    public String getNombre(){
        return this.nombre;
    }
    public int getPrecio(String plato){
        if(!this.estaDisponible(plato)){
            throw new IllegalArgumentException("El plato no está disponible");
        }
        return this.platos.get(plato);
    }
    public boolean estaDisponible(String plato) {
        return this.platos.containsKey(plato);
    }
    public List<String> getPlatosBaratos(){
        List<String> platosBaratos = new ArrayList<>();
        for(String plato: this.platos.keySet()){
            if(this.platos.get(plato)<12){
                platosBaratos.add(plato);
            }
        }
        return platosBaratos;
    }
    public int getCuenta(String[] platosConsumidos){
        int suma = 0;
        for(int i=0; i<platosConsumidos.length; i++){
            suma+=this.getPrecio(platosConsumidos[i]); //no saltaría ninguna excepción porque
            //los platos que aparecen consumidos están seguro en el restaurante
        }
        return suma;
    }


}
