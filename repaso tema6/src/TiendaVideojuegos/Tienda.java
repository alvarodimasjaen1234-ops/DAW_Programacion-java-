package TiendaVideojuegos;

import java.util.ArrayList;

public class Tienda {
    private ArrayList<VideoJuego> listaJuegos;

    public Tienda(){
        this.listaJuegos=new ArrayList<>();
    }

    public void agregarJuego(VideoJuego v){
        this.listaJuegos.add(v);
    }

    public void mostrarCatalogo(){
        double total=0;


        for (VideoJuego j: listaJuegos){
            System.out.println(j.toString());
            total+=j.calcularPrecioFinal();
        }
        System.out.println("Total de ventas potenciales:" + total + "€");
    }
}
